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
import com.lucifer.common.domain.business.LotterySsqDrawEntity;
import com.lucifer.common.domain.business.dto.LotterySsqDrawDto;
import com.lucifer.common.domain.business.query.LotterySsqDrawQuery;
import com.lucifer.business.service.LotterySsqDrawService;
import com.lucifer.common.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import javax.validation.Valid;


@RestController
@RequestMapping("/business/drawSsq")
@RequiredArgsConstructor
public class LotterySsqDrawController extends BaseController {

    private final LotterySsqDrawService lotterySsqDrawService;

    @GetMapping("/list")
    public TableDataInfo list(LotterySsqDrawQuery query) {
        startPage();
        List<LotterySsqDrawDto> list = lotterySsqDrawService.selectLotterySsqDrawList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotterySsqDrawService.selectLotterySsqDrawById(id));
    }

}
