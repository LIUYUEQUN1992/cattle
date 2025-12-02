package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryKl8DrawService;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.page.TableDataInfo;
import com.lucifer.common.domain.business.dto.LotteryKl8DrawDto;
import com.lucifer.common.domain.business.query.LotteryKl8DrawQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/business/drawKl8")
@RequiredArgsConstructor
public class LotteryKl8DrawController extends BaseController {

    private final LotteryKl8DrawService lotteryKl8DrawService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryKl8DrawQuery query) {
        startPage();
        List<LotteryKl8DrawDto> list = lotteryKl8DrawService.selectLotteryKl8DrawList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotteryKl8DrawService.selectLotteryKl8DrawById(id));
    }

}
