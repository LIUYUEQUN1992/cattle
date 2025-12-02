package com.lucifer.common.domain.business;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.springframework.security.core.parameters.P;

import java.math.BigDecimal;
import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_member_coupon`")
public class LotteryMemberCouponEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private Long couponId;//卡券ID

    private String couponName;//卡券名称

    private Long couponType;//卡券类型

    private Long memberId;//用户ID

    private Date startTime;//开始时间

    private Date endTime;//过期时间

    private String status;//状态（0:未使用 1:已使用 2:已过期）

    private BigDecimal faceValue;

    private BigDecimal minSpend;

}
