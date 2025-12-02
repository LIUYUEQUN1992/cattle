package com.lucifer.business.service;

import java.util.List;

import com.lucifer.common.domain.business.dto.LotterySsqDrawDto;
import com.lucifer.common.domain.business.query.LotterySsqDrawQuery;


public interface LotterySsqDrawService {

    LotterySsqDrawDto selectLotterySsqDrawById(Long id);

    List<LotterySsqDrawDto> selectLotterySsqDrawList(LotterySsqDrawQuery query);

    void insertLotterySsqDraw(LotterySsqDrawDto lotterySsqDraw);

    void updateLotterySsqDraw(LotterySsqDrawDto lotterySsqDraw);

    void deleteLotterySsqDrawByIds(Long[] ids);

    void deleteLotterySsqDrawById(Long id);
}
