package com.lucifer.common.domain.business.query;
import lombok.Data;

import java.util.Map;


@Data
public class LotteryQlcDrawQuery {

    private String lotteryNo;

    private Map<String, Object> params;

}
