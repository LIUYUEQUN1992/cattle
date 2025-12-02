package com.lucifer.common.domain.business.dto;

import lombok.Data;

import java.util.List;

@Data
public class LotteryMemberSignIndexDto {
    private long signCount;
    private Integer signTomorrow;
    private long myFb;

    private List<LotterySignRewardDto> items;
}
