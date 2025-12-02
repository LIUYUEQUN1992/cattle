package com.lucifer.business.service;

import java.util.List;

import com.lucifer.common.domain.business.dto.LotteryCouponDto;
import com.lucifer.common.domain.business.query.LotteryCouponQuery;


public interface LotteryCouponService {

    LotteryCouponDto selectLotteryCouponById(Long id);

    List<LotteryCouponDto> selectLotteryCouponList(LotteryCouponQuery query);

    void insertLotteryCoupon(LotteryCouponDto lotteryCoupon);

    void updateLotteryCoupon(LotteryCouponDto lotteryCoupon);

    void deleteLotteryCouponByIds(Long[] ids);

    void deleteLotteryCouponById(Long id);
}
