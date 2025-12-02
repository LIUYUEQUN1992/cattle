package com.lucifer.business.controller;

import com.lucifer.business.service.LotteryNewsService;
import com.lucifer.common.annotation.Log;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.page.TableDataInfo;
import com.lucifer.common.domain.business.dto.LotteryNewsDto;
import com.lucifer.common.domain.business.query.LotteryNewsQuery;
import com.lucifer.common.enums.BusinessType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/business/news")
@RequiredArgsConstructor
public class LotteryNewsController extends BaseController {

    private final LotteryNewsService lotteryNewsService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryNewsQuery query) {
        startPage();
        List<LotteryNewsDto> list = lotteryNewsService.selectLotteryNewsList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotteryNewsService.selectLotteryNewsById(id));
    }

    @Log(title = "新增彩票资讯", businessType = BusinessType.INSERT)
    @PostMapping
    public Result add(@Valid @RequestBody LotteryNewsDto dto) {
        lotteryNewsService.insertLotteryNews(dto);
        return Result.success();
    }

    @Log(title = "修改彩票资讯", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result edit(@Valid @RequestBody LotteryNewsDto dto) {
        lotteryNewsService.updateLotteryNews(dto);
        return Result.success();
    }

    @Log(title = "删除彩票资讯", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Result remove(@PathVariable Long[] ids) {
        lotteryNewsService.deleteLotteryNewsByIds(ids);
        return Result.success();
    }
}
