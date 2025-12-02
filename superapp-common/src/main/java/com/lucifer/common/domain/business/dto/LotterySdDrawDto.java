package com.lucifer.common.domain.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lucifer.common.utils.StringUtils;
import lombok.Data;

import java.util.Date;


@Data
public class LotterySdDrawDto {

    private Long id;//记录ID

    private String lotteryNo;//彩票期号（如20250219-001）

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date drawDate;//开奖日期

    private String winningNumbers;//中奖号码（JSON存储，如[1,5,8,12,20]）

    private String sales;//销售额

    public void setSales(String sales) {
        this.sales = StringUtils.formatWithCommas(sales);
    }

}
