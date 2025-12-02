package com.lucifer.common.domain.business.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class LotteryMemberCouponsDto {

    private String memberId;

    private List<LotteryMemberCouponsItemDto> itemsOne = new ArrayList<>();

    private Integer oneNums;

    private List<LotteryMemberCouponsItemDto> itemsTwo = new ArrayList<>();

    private Integer twoNums;

    private List<LotteryMemberCouponsItemDto> itemsThree = new ArrayList<>();

    private Integer threeNums;

}
