package com.lucifer.common.domain.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class LotteryMemberCouponsItemDto {

    private Long id;

    private Long memberId;

    private Long couponId;

    private Long couponType;//卡券类型

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endTime;

    private String couponName;

    private String status;

    private BigDecimal faceValue;

    private BigDecimal minSpend;
}
