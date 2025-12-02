package com.lucifer.common.domain.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;


@Data
public class LotteryKl8DrawDetailDto {

    private Long id;//记录ID

    private String lotteryNo;//彩票期号（关联 lottery_draw 表）

    private Long nums;//选号个数

    private String prizeLevel;//奖项等级（如 选几中几）

    private Long winningCount;//全国中奖总注数

    private BigDecimal prizeAmount;//单注中奖金额


}
