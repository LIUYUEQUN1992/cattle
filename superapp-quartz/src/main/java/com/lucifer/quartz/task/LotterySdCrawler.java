package com.lucifer.quartz.task;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.common.domain.business.LotterySdDrawEntity;
import com.lucifer.common.domain.business.mapper.LotterySdDrawMapper;
import com.lucifer.common.utils.DateUtils;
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
@Component("LotterySdCrawler")
@RequiredArgsConstructor
public class LotterySdCrawler {
    private static final String BASE_URL = "https://www.cwl.gov.cn/cwl_admin/front/cwlkj/search/kjxx/findDrawNotice";

    private static final String name = "3d";

    private final LotterySdDrawMapper lotterySdDrawMapper;

    public void updateDateByNum(Integer num) {
        List<JSONObject> results = fetchLotteryResults(num);
        if (!ObjectUtils.isEmpty(results)) {
            for (int i = 0; i < results.size(); i++) {
                JSONObject jsonObject = results.get(i);
                String lotteryNo = jsonObject.getString("code");
                Long nums = lotterySdDrawMapper.selectJoinCount(
                        MPJWrappers.<LotterySdDrawEntity>lambdaJoin().eq(LotterySdDrawEntity::getLotteryNo, lotteryNo)
                );
                if (nums > 0) {
                    continue;
                }

                String drawDate = jsonObject.getString("date");
                String red = jsonObject.getString("red");
                String sales = jsonObject.getString("sales");

                LotterySdDrawEntity lotterySdDraw = new LotterySdDrawEntity();
                lotterySdDraw.setLotteryNo(lotteryNo);
                lotterySdDraw.setDrawDate(DateUtils.parseDate(drawDate.split("\\(")[0]));
                lotterySdDraw.setSales(sales);
                lotterySdDraw.setWinningNumbers(red);
                lotterySdDrawMapper.insert(lotterySdDraw);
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
