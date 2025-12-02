package com.lucifer.business.controller;

import com.lucifer.business.service.LotterySdDrawService;
import com.lucifer.common.core.controller.BaseController;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.page.TableDataInfo;
import com.lucifer.common.domain.business.dto.LotterySdDrawDto;
import com.lucifer.common.domain.business.query.LotterySdDrawQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/business/drawSd")
@RequiredArgsConstructor
public class LotterySdDrawController extends BaseController {

    private final LotterySdDrawService lotterySdDrawService;

    @GetMapping("/list")
    public TableDataInfo list(LotterySdDrawQuery query) {
        startPage();
        List<LotterySdDrawDto> list = lotterySdDrawService.selectLotterySdDrawList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotterySdDrawService.selectLotterySdDrawById(id));
    }
}
