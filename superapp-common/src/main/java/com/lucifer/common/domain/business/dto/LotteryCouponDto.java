package com.lucifer.common.domain.business.dto;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;


@Data
public class LotteryCouponDto {

    private Long id;//卡券ID

    private String name;//卡券名称

    private Long couponType;//卡券类型

    private BigDecimal faceValue;//面值

    private BigDecimal minSpend;//最低消费金额

    private Integer validDays;//有效期（单位：天）



}
