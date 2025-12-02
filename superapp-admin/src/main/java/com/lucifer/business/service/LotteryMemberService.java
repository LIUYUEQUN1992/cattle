package com.lucifer.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lucifer.common.domain.business.LotteryMember;
import com.lucifer.common.domain.business.dto.LotteryMemberAccountDto;
import com.lucifer.common.domain.business.dto.LotteryMemberCouponsDto;
import com.lucifer.common.domain.business.dto.LotteryMemberSignIndexDto;
import com.lucifer.common.domain.business.dto.LotterySignRewardDto;
import com.lucifer.common.domain.business.query.LotteryMemberAccountQuery;
import com.lucifer.common.domain.business.query.LotteryMemberCouponQuery;

import java.util.List;
import java.util.Map;

public interface LotteryMemberService extends IService<LotteryMember> {
    LotteryMember login(String openid, String encryptedData, String iv, String inviterId);

    LotteryMember getMemberInfo(String token);

    LotteryMemberAccountDto accountInfo(LotteryMemberAccountQuery query, String token);

    void signReward(Long memberId);

    LotteryMemberSignIndexDto signRewardList(Long memberId);

    Map<String, Object> handleLogin(String code);

    LotteryMemberCouponsDto couponsInfo(LotteryMemberCouponQuery query, String token);
}
