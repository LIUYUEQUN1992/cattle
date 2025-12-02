package com.lucifer.business.service;

import java.util.List;

import com.lucifer.common.domain.business.dto.LotteryBannerDto;
import com.lucifer.common.domain.business.query.LotteryBannerQuery;


public interface LotteryBannerService {

    LotteryBannerDto selectLotteryBannerById(Long id);

    List<LotteryBannerDto> selectLotteryBannerList(LotteryBannerQuery query);

    void insertLotteryBanner(LotteryBannerDto lotteryBanner);

    void updateLotteryBanner(LotteryBannerDto lotteryBanner);

    void deleteLotteryBannerByIds(Long[] ids);

    void deleteLotteryBannerById(Long id);
}
