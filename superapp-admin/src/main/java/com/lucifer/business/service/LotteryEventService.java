package com.lucifer.business.service;

import java.util.List;

import com.lucifer.common.domain.business.dto.LotteryEventDto;
import com.lucifer.common.domain.business.query.LotteryEventQuery;


public interface LotteryEventService {

    LotteryEventDto selectLotteryEventById(Long id, String memberId);

    List<LotteryEventDto> selectLotteryEventList(LotteryEventQuery query);

    void insertLotteryEvent(LotteryEventDto lotteryEvent);

    void updateLotteryEvent(LotteryEventDto lotteryEvent);

    void deleteLotteryEventByIds(Long[] ids);

    void deleteLotteryEventById(Long id);
}
