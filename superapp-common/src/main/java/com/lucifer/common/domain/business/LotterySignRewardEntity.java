package com.lucifer.common.domain.business;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_sign_reward`")
public class LotterySignRewardEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private Long memberId;//用户ID

    private Integer weekNumber;//周几

    private BigDecimal rewardAmount;//奖励福币数量

    private Date rewardTime;//领取时间

    private String dateStr;//当前日期

    private Boolean isDq;//是否当前周

    private Boolean isLq;//是否领取

}
