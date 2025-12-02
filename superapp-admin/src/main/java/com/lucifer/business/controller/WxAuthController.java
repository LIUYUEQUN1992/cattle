package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryMemberService;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.domain.business.LotteryMember;
import com.lucifer.common.domain.business.query.LotteryWxLoginQuery;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/business/api/wx")
public class WxAuthController {

    @Resource
    private LotteryMemberService lotteryMemberService;

    @PostMapping("/login")
    public Result login(@RequestBody LotteryWxLoginQuery query) {
        String code = query.getCode();
        Map<String, Object> result = lotteryMemberService.handleLogin(code);
        return Result.success(result);
    }

    @PostMapping("/bindPhone")
    public Result wxLogin(@RequestBody LotteryWxLoginQuery query) {
        String openid = query.getOpenid();
        String encryptedData = query.getEncryptedData();
        String iv = query.getIv();
        String inviterId = query.getInviterId();
        LotteryMember login = lotteryMemberService.login(openid, encryptedData, iv, inviterId);
        return Result.success(login);
    }
}
