package com.lucifer.business.service;

import com.lucifer.common.domain.business.dto.LotteryQlcDrawDto;
import com.lucifer.common.domain.business.query.LotteryQlcDrawQuery;

import java.util.List;


public interface LotteryQlcDrawService {

    LotteryQlcDrawDto selectLotteryQlcDrawById(Long id);

    List<LotteryQlcDrawDto> selectLotteryQlcDrawList(LotteryQlcDrawQuery query);

}
