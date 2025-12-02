package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotterySdDrawService;
import com.lucifer.common.domain.business.LotterySdDrawEntity;
import com.lucifer.common.domain.business.dto.LotterySdDrawDto;
import com.lucifer.common.domain.business.mapper.LotterySdDrawMapper;
import com.lucifer.common.domain.business.query.LotterySdDrawQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotterySdDrawServiceImpl implements LotterySdDrawService {

    private final LotterySdDrawMapper lotterySdDrawMapper;

    @Override
    public LotterySdDrawDto selectLotterySdDrawById(Long id) {
        return lotterySdDrawMapper.selectJoinOne(LotterySdDrawDto.class,
                MPJWrappers.<LotterySdDrawEntity>lambdaJoin().selectAll(LotterySdDrawEntity.class).eq(LotterySdDrawEntity::getId, id));
    }

    @Override
    public List<LotterySdDrawDto> selectLotterySdDrawList(LotterySdDrawQuery query) {
        return lotterySdDrawMapper.selectJoinList(
                LotterySdDrawDto.class,
                MPJWrappers.<LotterySdDrawEntity>lambdaJoin().selectAll(LotterySdDrawEntity.class)
//                        .selectAs(另外一个实体类::某个属性, LotterySdDrawDto::某个需要映射到dto的属性)
//                        .leftJoin(另外一个实体类.class, 另外一个实体类::关联条件字段, LotterySdDrawEntity::关联条件字段)
        );
    }

}
