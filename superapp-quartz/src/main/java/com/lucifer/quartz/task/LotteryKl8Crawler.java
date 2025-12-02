package com.lucifer.quartz.task;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.common.domain.business.LotteryKl8DrawDetailEntity;
import com.lucifer.common.domain.business.LotteryKl8DrawEntity;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawDetailMapper;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawMapper;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawDetailMapper;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawMapper;
import com.lucifer.common.utils.DateUtils;
import com.lucifer.common.utils.StringUtils;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;


/**
 * 定时任务调度测试
 *
 * @author lucifer
 */
@Component("LotteryKl8Crawler")
@RequiredArgsConstructor
public class LotteryKl8Crawler {
    private static final String BASE_URL = "https://www.cwl.gov.cn/cwl_admin/front/cwlkj/search/kjxx/findDrawNotice";

    private static final String name = "kl8";

    private final LotteryKl8DrawMapper lotteryKl8DrawMapper;

    private final LotteryKl8DrawDetailMapper lotteryKl8DrawDetailMapper;

    public void updateDateByNum(Integer num) {
        List<JSONObject> results = fetchLotteryResults(num);
        if (!ObjectUtils.isEmpty(results)) {
            for (int i = 0; i < results.size(); i++) {
                JSONObject jsonObject = results.get(i);
                String lotteryNo = jsonObject.getString("code");
                Long nums = lotteryKl8DrawMapper.selectJoinCount(
                        MPJWrappers.<LotteryKl8DrawEntity>lambdaJoin().eq(LotteryKl8DrawEntity::getLotteryNo, lotteryNo)
                );
                if (nums>0){
                    continue;
                }

                String drawDate = jsonObject.getString("date");
                String red = jsonObject.getString("red");
                String sales = jsonObject.getString("sales");
                String poolmoney = jsonObject.getString("poolmoney");
                String content = jsonObject.getString("content");
                String prizegrades = jsonObject.getString("prizegrades");

                LotteryKl8DrawEntity lotteryKl8Draw = new LotteryKl8DrawEntity();
                lotteryKl8Draw.setLotteryNo(lotteryNo);
                lotteryKl8Draw.setDrawDate(DateUtils.parseDate(drawDate.split("\\(")[0]));
                lotteryKl8Draw.setJackpot(poolmoney);
                lotteryKl8Draw.setSales(sales);
                lotteryKl8Draw.setWinningNumbers(red);
                lotteryKl8Draw.setContent(content);
                lotteryKl8DrawMapper.insert(lotteryKl8Draw);
                //删除原来的详情
                lotteryKl8DrawDetailMapper.deleteJoin(MPJWrappers.<LotteryKl8DrawDetailEntity>lambdaJoin().eq(LotteryKl8DrawDetailEntity::getLotteryNo, lotteryNo));

                JSONArray resultArray = JSONArray.parseArray(prizegrades);
                List<JSONObject> prizegradesList = new ArrayList<>();

                for (int j = 0; j < resultArray.size(); j++) {
                    prizegradesList.add(resultArray.getJSONObject(j));
                }

                for (JSONObject object : prizegradesList) {
                    String type = object.getString("type");
                    String typenum = object.getString("typenum");
                    if (StringUtils.isEmpty(typenum)){
                        continue;
                    }
                    String typemoney = object.getString("typemoney");
                    LotteryKl8DrawDetailEntity drawDetailEntity = new LotteryKl8DrawDetailEntity();
                    drawDetailEntity.setLotteryNo(lotteryNo);
                    drawDetailEntity.setNums(StringUtils.convertToNumsKl8(type));
                    drawDetailEntity.setPrizeLevel(StringUtils.convertToPrizeKl8(type));
                    drawDetailEntity.setWinningCount(Integer.parseInt(typenum));
                    drawDetailEntity.setPrizeAmount(typemoney);
                    lotteryKl8DrawDetailMapper.insert(drawDetailEntity);
                }

            }
        }
    }

    public static List<JSONObject> fetchLotteryResults(int pageSize) {
        String url = BASE_URL + "?name=" + name + "&pageNo=1&pageSize=" + pageSize + "&systemType=PC";

        HttpResponse<String> response = Unirest.get(url)
                .header("User-Agent", "Apifox/1.0.0 (https://apifox.com)")
                .header("Accept", "*/*")
                .header("Host", "www.cwl.gov.cn")
                .header("Connection", "keep-alive")
                .header("Cookie", "HMF_CI=deb6d6dcbb6d9ade76e545f0ab1a4d857ef7b9dbd6b70aca42a1227a49840634bea2f0abc0c1866157d980adc973ed4dd3fa3f085f4f651ee3e25bc64a6ec71bb5")
                .asString();

        if (response.getStatus() == 200) {
            String body = response.getBody();
            JSONObject jsonResponse = JSONObject.parseObject(body);
            // 处理 state=0 的情况
            if (jsonResponse.getInteger("state") == 0) {
                JSONArray resultArray = jsonResponse.getJSONArray("result");
                List<JSONObject> results = new ArrayList<>();

                for (int i = 0; i < resultArray.size(); i++) {
                    results.add(resultArray.getJSONObject(i));
                }
                return results;
            } else {
                System.out.println("查询失败: " + jsonResponse.getString("message"));
            }
        } else {
            System.out.println("请求失败，HTTP 状态码: " + response.getStatus());
        }

        return null;
    }

    /*public static void main(String[] args) {
        List<JSONObject> results = fetchLotteryResults(5);
        if (results != null) {
            results.forEach(System.out::println);
        }
    }*/
}
