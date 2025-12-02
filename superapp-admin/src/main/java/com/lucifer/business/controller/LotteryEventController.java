package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryEventService;
import com.lucifer.common.annotation.Log;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.page.TableDataInfo;
import com.lucifer.common.domain.business.dto.LotteryEventDto;
import com.lucifer.common.domain.business.query.LotteryEventQuery;
import com.lucifer.common.enums.BusinessType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/business/event")
@RequiredArgsConstructor
public class LotteryEventController extends BaseController {

    private final LotteryEventService lotteryEventService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryEventQuery query) {
        startPage();
        List<LotteryEventDto> list = lotteryEventService.selectLotteryEventList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id, String memberId) {
        return success(lotteryEventService.selectLotteryEventById(id, memberId));
    }

    @Log(title = "新增彩票活动", businessType = BusinessType.INSERT)
    @PostMapping
    public Result add(@Valid @RequestBody LotteryEventDto dto) {
        lotteryEventService.insertLotteryEvent(dto);
        return Result.success();
    }

    @Log(title = "修改彩票活动", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result edit(@Valid @RequestBody LotteryEventDto dto) {
        lotteryEventService.updateLotteryEvent(dto);
        return Result.success();
    }

    @Log(title = "删除彩票活动", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Result remove(@PathVariable Long[] ids) {
        lotteryEventService.deleteLotteryEventByIds(ids);
        return Result.success();
    }
}
