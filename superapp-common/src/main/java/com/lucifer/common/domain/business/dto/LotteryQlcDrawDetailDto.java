package com.lucifer.common.domain.business.dto;

import lombok.Data;


@Data
public class LotteryQlcDrawDetailDto {

    private Long id;//记录ID

    private String lotteryNo;//彩票期号

    private String prizeLevel;//奖项等级

    private Long winningCount;//全国中奖总注数

    private String prizeAmount;//单注中奖金额

}

