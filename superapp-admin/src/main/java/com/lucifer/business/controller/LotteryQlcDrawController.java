package com.lucifer.business.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lucifer.common.annotation.Log;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.enums.BusinessType;
import com.lucifer.common.domain.business.LotteryQlcDrawEntity;
import com.lucifer.common.domain.business.dto.LotteryQlcDrawDto;
import com.lucifer.common.domain.business.query.LotteryQlcDrawQuery;
import com.lucifer.business.service.LotteryQlcDrawService;
import com.lucifer.common.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import javax.validation.Valid;


@RestController
@RequestMapping("/business/drawQlc")
@RequiredArgsConstructor
public class LotteryQlcDrawController extends BaseController {

    private final LotteryQlcDrawService lotteryQlcDrawService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryQlcDrawQuery query) {
        startPage();
        List<LotteryQlcDrawDto> list = lotteryQlcDrawService.selectLotteryQlcDrawList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotteryQlcDrawService.selectLotteryQlcDrawById(id));
    }
}
