package com.lucifer.business.service;

import java.util.List;

import com.lucifer.common.domain.business.dto.LotteryKl8DrawDto;
import com.lucifer.common.domain.business.query.LotteryKl8DrawQuery;


public interface LotteryKl8DrawService {

    LotteryKl8DrawDto selectLotteryKl8DrawById(Long id);

    List<LotteryKl8DrawDto> selectLotteryKl8DrawList(LotteryKl8DrawQuery query);

}
