package com.lucifer.common.utils.ip;


import com.lucifer.common.utils.StringUtils;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import com.maxmind.geoip2.record.City;
import com.maxmind.geoip2.record.Country;
import com.maxmind.geoip2.record.Subdivision;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import reactor.util.annotation.Nullable;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;

/**
 * 获取地址类
 *
 * @author ruoyi
 */
@Component
public class AddressUtils {

    private static final Logger log = LoggerFactory.getLogger(AddressUtils.class);

    public static final String UNKNOWN = "XX XX";
    private static DatabaseReader reader;
    //因为手动替换数据库后会有延迟,所以每12小时重新加载一次IP数据库(重启服务则立即生效)
    private static long readerTimer = 0;

    /**
     * 加载IP数据库
     * 使用本地IP库
     *
     * @return
     * @throws IOException
     */
    private static DatabaseReader getReader() throws IOException {
        long l = System.currentTimeMillis();
        if (reader == null || (l - readerTimer) > (720 * 60 * 1000)) {
            //服务器路径
            File database = new File("/home/GeoLite2-City/GeoLite2-City.mmdb");
            if (!database.exists()) {
                //本地开发路径
                database = new File("C:/address-db/GeoLite2-City_20230131/GeoLite2-City.mmdb");
            }
            //IP库实例
            reader = new DatabaseReader.Builder(database).build();
            //设置IP库更新时间
            readerTimer = l;
            System.out.println("IP数据库加载完毕!耗时:" + (System.currentTimeMillis() - l) + "/ms");
        }
        return reader;
    }


    /**
     * 根据IP获取地理信息和经纬度
     *
     * @param ipStr    IPv4/IPv6
     * @param language 输出语言
     * @return str
     */
    public static String getAddressCountry(String ipStr, @Nullable String language) {
        // 内网不查询
        if (IpUtils.internalIp(ipStr)) {
            return "内网IP";
        }
        if (StringUtils.isEmpty(ipStr)) {
            return UNKNOWN;
        }
        StringBuilder ret;
        try {
            ret = new StringBuilder();
            if (StringUtils.isEmpty(language)) {
                language = "zh-CN";
            } else {
                language = language.replaceAll("_", "-");
            }
            boolean isLanUS = language.equals("en-US");
            String lan = language;

            InetAddress ipAddress = InetAddress.getByName(ipStr.trim());
            // Replace "city" with the appropriate method for your database, e.g.,
            CityResponse response = getReader().city(ipAddress);
            //国家
            Country country = response.getCountry();
            String countryName = isLanUS ? country.getName() : country.getNames().get(lan);
            if (StringUtils.isEmpty(countryName) && !lan.equals("zh-CN")) {
                //当前语言没有翻译版本时,默认使用简体中文
                lan = "zh-CN";
                countryName = country.getNames().get(lan);
            }
            if (StringUtils.isNotEmpty(countryName)) {
                ret.append(" " + countryName);
            }
        } catch (Exception e) {
            log.error("获取地理位置异常 {}", ipStr);
            return UNKNOWN;
        }
        return ret.toString();
    }

    /**
     * 根据IP获取地理信息
     *
     * @param ipStr    IPv4/IPv6
     * @param language 输出语言
     * @return str
     */
    public static String getAddressOnly(String ipStr, @Nullable String language) {
        if (StringUtils.isBlank(ipStr)) {
            return UNKNOWN;
        }
        String ip = ipStr.trim();
        // 内网不查询
        if (IpUtils.internalIp(ip) || ip.contains("192.168.0.")) {
            return "内网IP";
        }

        if (StringUtils.isEmpty(ip)) {
            return UNKNOWN;
        }
        StringBuilder ret;
        try {
            ret = new StringBuilder();
            if (StringUtils.isBlank(language)) {
                language = "zh-CN";
            } else {
                language = language.replaceAll("_", "-");
            }
            boolean isLanUS = language.equals("en-US");
            String lan = language;
            InetAddress ipAddress = InetAddress.getByName(ip);
            CityResponse response = getReader().city(ipAddress);
            //国家
            Country country = response.getCountry();
            String countryName = isLanUS ? country.getName() : country.getNames().get(lan);
            if (StringUtils.isEmpty(countryName) && !lan.equals("zh-CN")) {
                //当前语言没有翻译版本时,默认使用简体中文
                lan = "zh-CN";
                countryName = country.getNames().get(lan);
            }
            if (StringUtils.isNotEmpty(countryName)) {
                ret.append(" " + countryName);
            }
            //区
            Subdivision subdivision = response.getMostSpecificSubdivision();
            String subdivisionName = isLanUS ? subdivision.getName() : subdivision.getNames().get(lan);
            if (StringUtils.isNotEmpty(subdivisionName)) {
                ret.append(" " + subdivisionName);
            }
            //城市
            City city = response.getCity();
            String cityName = isLanUS ? city.getName() : city.getNames().get(lan);
            if (StringUtils.isNotEmpty(cityName) && !cityName.equalsIgnoreCase(subdivisionName)) {
                ret.append(" " + cityName);
            }
        } catch (Exception e) {
            log.error("获取地理位置异常 {},{}", ip, e);
            return UNKNOWN;
        }
        return ret.toString();
    }


}
