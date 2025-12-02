package com.lucifer.common.domain.business;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_coupon`")
public class LotteryCouponEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String name;//卡券名称

    private Long couponType;//卡券类型（1: 现金券 2: 彩票抵扣券 3: 刮刮乐抵扣卷 4：赠品卷 5：打折卷）

    private BigDecimal faceValue;//面值（折扣券为折扣率，现金券为金额）

    private BigDecimal minSpend;//最低消费金额（满减限制）

    private Date createdAt;//创建时间

    private Date updatedAt;//更新时间

    private Integer validDays;//有效期（单位：天）

}
