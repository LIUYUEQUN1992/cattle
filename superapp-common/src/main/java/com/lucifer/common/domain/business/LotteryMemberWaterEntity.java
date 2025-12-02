package com.lucifer.common.domain.business;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("lottery_balance_water")
public class LotteryMemberWaterEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private Long memberId;

    private String description;

    private BigDecimal amount;

    private Date transactionTime;
}
