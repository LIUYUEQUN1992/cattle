package com.lucifer.business.service;

import com.lucifer.common.domain.business.dto.LotteryNewsDto;
import com.lucifer.common.domain.business.query.LotteryNewsQuery;

import java.util.List;


public interface LotteryNewsService {

    LotteryNewsDto selectLotteryNewsById(Long id);

    List<LotteryNewsDto> selectLotteryNewsList(LotteryNewsQuery query);

    void insertLotteryNews(LotteryNewsDto lotteryNews);

    void updateLotteryNews(LotteryNewsDto lotteryNews);

    void deleteLotteryNewsByIds(Long[] ids);

    void deleteLotteryNewsById(Long id);
}
