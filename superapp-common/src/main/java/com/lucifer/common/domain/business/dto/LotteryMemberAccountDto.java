package com.lucifer.common.domain.business.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class LotteryMemberAccountDto {

    private String memberId;

    private BigDecimal fb;

    private List<LotteryMemberAccountItemDto> items;
}
