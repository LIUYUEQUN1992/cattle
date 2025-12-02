package com.lucifer.web.controller.common;

import com.lucifer.common.config.RuoYiConfig;
import com.lucifer.common.config.ServerConfig;
import com.lucifer.common.constant.Constants;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.utils.StringUtils;
import com.lucifer.common.utils.file.FileUploadUtils;
import com.lucifer.common.utils.file.FileUtils;
import lombok.RequiredArgsConstructor;
import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.client.LaxRedirectStrategy;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 通用请求处理
 *
 * @author lucifer
 */
@RestController
@RequestMapping("/common")
@RequiredArgsConstructor
public class CommonController {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);


    private final ServerConfig serverConfig;

    private static final String FILE_DELIMETER = ",";

    /**
     * 通用下载请求
     *
     * @param fileName 文件名称
     * @param delete   是否删除
     */
    @GetMapping("/download")
    public void fileDownload(String fileName, Boolean delete, HttpServletResponse response, HttpServletRequest request) {
        try {
            if (!FileUtils.checkAllowDownload(fileName)) {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
            String filePath = RuoYiConfig.getDownloadPath() + fileName;

            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete) {
                FileUtils.deleteFile(filePath);
            }
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }

    // 请求和响应数据模型
    static class ImageRequest {
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    @PostMapping("/fetchImage")
    public Result fetchImage(@RequestBody ImageRequest request) {
        try {
            String imageUrl = request.getUrl();
            MultipartFile multipartFile = downloadWithHttpClient(imageUrl);

            if (multipartFile == null) {
                return Result.error("下载图片失败");
            }
            return this.uploadFile(multipartFile);

        } catch (Exception e) {
            return Result.error("服务器错误：" + e.getMessage());
        }
    }

    public static MultipartFile downloadWithHttpClient(String imageUrl) throws IOException {
        CloseableHttpClient client = HttpClients.custom()
                .setRedirectStrategy(new LaxRedirectStrategy()) // 自动处理重定向
                .build();

        HttpGet request = new HttpGet(imageUrl);
        request.setHeader("User-Agent", "Mozilla/5.0");
        request.setHeader("Referer", "https://www.cwl.gov.cn/");

        try (CloseableHttpResponse response = client.execute(request)) {
            byte[] data = EntityUtils.toByteArray(response.getEntity());
            String filename = extractFilenameFromResponse(response);
            return new CustomMultipartFile(data, filename,
                    response.getFirstHeader("Content-Type").getValue());
        }
    }

    /**
     * 从HttpResponse中提取文件名
     *
     * @param response CloseableHttpResponse对象
     * @return 解析出的文件名（若无法解析则返回随机文件名）
     */
    private static String extractFilenameFromResponse(CloseableHttpResponse response) {
        // 1. 优先从Content-Disposition头获取
        Header dispositionHeader = response.getFirstHeader("Content-Disposition");
        if (dispositionHeader != null) {
            String filename = parseContentDisposition(dispositionHeader.getValue());
            if (filename != null) {
                return filename;
            }
        }

        // 3. 从Content-Type生成扩展名
        Header contentTypeHeader = response.getFirstHeader("Content-Type");
        if (contentTypeHeader != null) {
            String extension = getExtensionFromContentType(contentTypeHeader.getValue());
            return "download_" + System.currentTimeMillis() + extension;
        }

        // 4. 最终回退方案
        return "unknown_" + System.currentTimeMillis();
    }

    /**
     * 解析Content-Disposition头
     * 支持格式：
     * - attachment; filename="example.png"
     * - inline; filename=example.png
     * - filename*=UTF-8''%E6%B5%8B%E8%AF%95.txt
     */
    private static String parseContentDisposition(String disposition) {
        try {
            // 处理RFC 5987编码格式 (filename*=)
            Matcher m = Pattern.compile("filename\\*?=([^']+)'?[^']*'?([^;]+)").matcher(disposition);
            if (m.find()) {
                String encoding = m.group(1);
                String encodedName = m.group(2);
                if ("UTF-8".equalsIgnoreCase(encoding)) {
                    return URLDecoder.decode(encodedName, String.valueOf(StandardCharsets.UTF_8));
                }
            }

            // 处理普通格式
            m = Pattern.compile("filename=\"?([^\"]+)\"?").matcher(disposition);
            if (m.find()) {
                return m.group(1).replaceAll("[\\\\/:*?\"<>|]", "_"); // 替换非法字符
            }
        } catch (Exception e) {
            log.warn("解析Content-Disposition失败: {}", disposition, e);
        }
        return null;
    }

    /**
     * 根据Content-Type获取文件扩展名
     */
    private static String getExtensionFromContentType(String contentType) {
        Map<String, String> mimeToExt = new HashMap<>();
        mimeToExt.put("image/jpeg", ".jpg");
        mimeToExt.put("image/png", ".png");
        mimeToExt.put("image/gif", ".gif");
        mimeToExt.put("application/pdf", ".pdf");
        mimeToExt.put("text/plain", ".txt");

        String baseType = contentType.split(";")[0].trim();
        return mimeToExt.getOrDefault(baseType, ".dat");
    }

    /**
     * 通用上传请求（单个）
     */
    @PostMapping("/upload")
    public Result uploadFile(MultipartFile file) {
        try {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            Result ajax = Result.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }


    /**
     * 通用上传请求（多个）
     */
    @PostMapping("/uploads")
    public Result uploadFiles(List<MultipartFile> files) throws Exception {
        try {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files) {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.upload(filePath, file);
                String url = serverConfig.getUrl() + fileName;
                urls.add(url);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            Result ajax = Result.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 本地资源通用下载
     */
    @GetMapping("/download/resource")
    public void resourceDownload(String resource, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        try {
            if (!FileUtils.checkAllowDownload(resource)) {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }
}
