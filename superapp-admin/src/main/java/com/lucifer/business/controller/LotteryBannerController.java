package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryBannerService;
import com.lucifer.common.annotation.Log;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.page.TableDataInfo;
import com.lucifer.common.domain.business.dto.LotteryBannerDto;
import com.lucifer.common.domain.business.query.LotteryBannerQuery;
import com.lucifer.common.enums.BusinessType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/business/banner")
@RequiredArgsConstructor
public class LotteryBannerController extends BaseController {

    private final LotteryBannerService lotteryBannerService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryBannerQuery query) {
        startPage();
        List<LotteryBannerDto> list = lotteryBannerService.selectLotteryBannerList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotteryBannerService.selectLotteryBannerById(id));
    }

    @Log(title = "新增首页轮播图", businessType = BusinessType.INSERT)
    @PostMapping
    public Result add(@Valid @RequestBody LotteryBannerDto dto) {
        lotteryBannerService.insertLotteryBanner(dto);
        return Result.success();
    }

    @Log(title = "修改首页轮播图", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result edit(@Valid @RequestBody LotteryBannerDto dto) {
        lotteryBannerService.updateLotteryBanner(dto);
        return Result.success();
    }

    @Log(title = "删除首页轮播图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Result remove(@PathVariable Long[] ids) {
        lotteryBannerService.deleteLotteryBannerByIds(ids);
        return Result.success();
    }
}
