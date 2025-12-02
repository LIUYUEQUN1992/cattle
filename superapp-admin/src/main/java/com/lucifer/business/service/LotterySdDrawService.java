package com.lucifer.business.service;

import com.lucifer.common.domain.business.dto.LotterySdDrawDto;
import com.lucifer.common.domain.business.query.LotterySdDrawQuery;

import java.util.List;


public interface LotterySdDrawService {

    LotterySdDrawDto selectLotterySdDrawById(Long id);

    List<LotterySdDrawDto> selectLotterySdDrawList(LotterySdDrawQuery query);

}
