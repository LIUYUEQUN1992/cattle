package com.lucifer.common.domain.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lucifer.common.utils.StringUtils;
import lombok.Data;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;


@Data
public class LotterySsqDrawDto {

    private Long id;//记录ID

    private String lotteryNo;//彩票期号

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date drawDate;//开奖日期

    private String jackpot;//奖池金额

    private String winningNumbers;//中奖号码

    private String sales;//本期彩票销量

    private String content;//描述

    private List<LotterySsqDrawDetailDto> drawDetailDtos;

    public void setJackpot(String jackpot) {
        this.jackpot = StringUtils.formatWithCommas(jackpot);
    }

    public void setSales(String sales) {
        this.sales = StringUtils.formatWithCommas(sales);
    }
}
