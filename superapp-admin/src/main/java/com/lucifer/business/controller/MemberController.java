package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryMemberService;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.domain.business.query.LotteryMemberAccountQuery;
import com.lucifer.common.domain.business.query.LotteryMemberCouponQuery;
import com.lucifer.common.exception.ServiceException;
import com.lucifer.common.utils.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/business/member")
public class MemberController {

    @Resource
    private LotteryMemberService lotteryMemberService;

    @GetMapping
    public Result getMemberInfo(@RequestHeader(value = "token", required = false) String token) {
        if (StringUtils.isEmpty(token)) {
            throw new ServiceException("Token无效！", 401);
        }
        return Result.success(lotteryMemberService.getMemberInfo(token));
    }

    @GetMapping("/accountInfo")
    public Result accountInfo(LotteryMemberAccountQuery query, @RequestHeader(value = "token", required = false) String token) {
        if (StringUtils.isEmpty(token)) {
            throw new ServiceException("Token无效！", 401);
        }
        return Result.success(lotteryMemberService.accountInfo(query, token));
    }

    @GetMapping("/coupons")
    public Result couponsInfo(LotteryMemberCouponQuery query, @RequestHeader(value = "token", required = false) String token) {
        if (StringUtils.isEmpty(token)) {
            throw new ServiceException("Token无效！", 401);
        }
        return Result.success(lotteryMemberService.couponsInfo(query, token));
    }

    @GetMapping("/signRewardList")
    public Result signRewardList(@RequestHeader(value = "token", required = false) String token) {
        if (StringUtils.isEmpty(token)) {
            throw new ServiceException("Token无效！", 401);
        }
        Long memberId = Long.parseLong(token);
        return Result.success(lotteryMemberService.signRewardList(memberId));
    }

    @GetMapping("/signReward")
    public Result signReward(@RequestHeader(value = "token", required = false) String token) {
        if (StringUtils.isEmpty(token)) {
            throw new ServiceException("Token无效！", 401);
        }
        Long memberId = Long.parseLong(token);
        lotteryMemberService.signReward(memberId);
        return Result.success();
    }
}
