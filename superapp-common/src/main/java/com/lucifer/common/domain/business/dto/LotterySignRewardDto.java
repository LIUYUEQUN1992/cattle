package com.lucifer.common.domain.business.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;


@Data
public class LotterySignRewardDto {

    private Long id;

    private Long memberId;//用户ID

    private Integer weekNumber;//周几

    private BigDecimal rewardAmount;//奖励福币数量

    private Date rewardTime;//领取时间

    private String dateStr;//当前日期

    private Boolean isDq;//是否当前周

    private Boolean isLq;//是否领取

}
