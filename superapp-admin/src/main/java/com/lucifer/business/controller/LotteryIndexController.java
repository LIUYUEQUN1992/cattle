package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryIndexService;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.domain.business.dto.LotteryLatelyDto;
import com.lucifer.common.domain.business.query.LotteryBannerQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/business/lately")
@RequiredArgsConstructor
public class LotteryIndexController extends BaseController {

    private final LotteryIndexService lotteryIndexService;

    @GetMapping("/list")
    public Result list() {
        LotteryLatelyDto lotteryLatelyDto = lotteryIndexService.selectLotteryLately();
        return Result.success(lotteryLatelyDto);
    }
}
