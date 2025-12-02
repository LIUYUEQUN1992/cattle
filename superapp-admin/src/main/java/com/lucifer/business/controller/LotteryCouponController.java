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
import com.lucifer.common.domain.business.LotteryCouponEntity;
import com.lucifer.common.domain.business.dto.LotteryCouponDto;
import com.lucifer.common.domain.business.query.LotteryCouponQuery;
import com.lucifer.business.service.LotteryCouponService;
import com.lucifer.common.core.page.TableDataInfo;
import lombok.RequiredArgsConstructor;
import javax.validation.Valid;


@RestController
@RequestMapping("/business/coupon")
@RequiredArgsConstructor
public class LotteryCouponController extends BaseController {

    private final LotteryCouponService lotteryCouponService;

    @GetMapping("/list")
    public TableDataInfo list(LotteryCouponQuery query) {
        startPage();
        List<LotteryCouponDto> list = lotteryCouponService.selectLotteryCouponList(query);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public Result getInfo(@PathVariable("id") Long id) {
        return success(lotteryCouponService.selectLotteryCouponById(id));
    }

    @Log(title = "新增卡券" , businessType = BusinessType.INSERT)
    @PostMapping
    public Result add(@Valid @RequestBody LotteryCouponDto dto) {
        lotteryCouponService.insertLotteryCoupon(dto);
        return Result.success();
    }

    @Log(title = "修改卡券" , businessType = BusinessType.UPDATE)
    @PutMapping
    public Result edit(@Valid @RequestBody LotteryCouponDto dto) {
        lotteryCouponService.updateLotteryCoupon(dto);
        return Result.success();
    }

    @Log(title = "删除卡券" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Result remove(@PathVariable Long[] ids) {
        lotteryCouponService.deleteLotteryCouponByIds(ids);
        return Result.success();
    }
}
