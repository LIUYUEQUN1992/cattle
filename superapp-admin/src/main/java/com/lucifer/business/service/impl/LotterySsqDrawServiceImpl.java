package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotterySsqDrawService;
import com.lucifer.common.domain.business.LotterySsqDrawDetailEntity;
import com.lucifer.common.domain.business.LotterySsqDrawEntity;
import com.lucifer.common.domain.business.dto.LotterySsqDrawDetailDto;
import com.lucifer.common.domain.business.dto.LotterySsqDrawDto;
import com.lucifer.common.domain.business.mapper.LotterySsqDrawDetailMapper;
import com.lucifer.common.domain.business.mapper.LotterySsqDrawMapper;
import com.lucifer.common.domain.business.query.LotterySsqDrawQuery;
import com.lucifer.common.utils.StringUtils;
import com.lucifer.common.utils.bean.BeanUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotterySsqDrawServiceImpl implements LotterySsqDrawService {

    private final LotterySsqDrawMapper lotterySsqDrawMapper;
    private final LotterySsqDrawDetailMapper lotterySsqDrawDetailMapper;

    @Override
    public LotterySsqDrawDto selectLotterySsqDrawById(Long id) {
        LotterySsqDrawDto lotterySsqDrawDto = lotterySsqDrawMapper.selectJoinOne(LotterySsqDrawDto.class,
                MPJWrappers.<LotterySsqDrawEntity>lambdaJoin().selectAll(LotterySsqDrawEntity.class).eq(LotterySsqDrawEntity::getId, id));
        if (!ObjectUtils.isEmpty(lotterySsqDrawDto)){
            String lotteryNo = lotterySsqDrawDto.getLotteryNo();
            List<LotterySsqDrawDetailDto> lotterySsqDrawDetailDtos = lotterySsqDrawDetailMapper.selectJoinList(LotterySsqDrawDetailDto.class,
                    MPJWrappers.<LotterySsqDrawDetailEntity>lambdaJoin().selectAll(LotterySsqDrawDetailEntity.class)
                            .eq(LotterySsqDrawDetailEntity::getLotteryNo, lotteryNo));
            lotterySsqDrawDto.setDrawDetailDtos(lotterySsqDrawDetailDtos);
        }
        return lotterySsqDrawDto;
    }

    @Override
    public List<LotterySsqDrawDto> selectLotterySsqDrawList(LotterySsqDrawQuery query) {
        Map<String, Object> params = query.getParams();
        List<LotterySsqDrawDto> lotterySsqDrawDtos;
        if (ObjectUtils.isEmpty(params)) {
            lotterySsqDrawDtos = lotterySsqDrawMapper.selectJoinList(
                    LotterySsqDrawDto.class,
                    MPJWrappers.<LotterySsqDrawEntity>lambdaJoin().selectAll(LotterySsqDrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotterySsqDrawEntity::getLotteryNo, query.getLotteryNo())
            );
        } else {
            lotterySsqDrawDtos = lotterySsqDrawMapper.selectJoinList(
                    LotterySsqDrawDto.class,
                    MPJWrappers.<LotterySsqDrawEntity>lambdaJoin().selectAll(LotterySsqDrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotterySsqDrawEntity::getLotteryNo, query.getLotteryNo())
                            .between(LotterySsqDrawEntity::getDrawDate, query.getParams().get("beginDrawDate"), query.getParams().get("endDrawDate"))
            );
        }
        if (!CollectionUtils.isEmpty(lotterySsqDrawDtos)){
            for (LotterySsqDrawDto lotterySsqDrawDto : lotterySsqDrawDtos) {
                List<LotterySsqDrawDetailDto> lotterySsqDrawDetailDtos = lotterySsqDrawDetailMapper.selectJoinList(LotterySsqDrawDetailDto.class,
                        MPJWrappers.<LotterySsqDrawDetailEntity>lambdaJoin().selectAll(LotterySsqDrawDetailEntity.class)
                                .eq(LotterySsqDrawDetailEntity::getLotteryNo, lotterySsqDrawDto.getLotteryNo()));
                lotterySsqDrawDto.setDrawDetailDtos(lotterySsqDrawDetailDtos);
            }
        }
        return lotterySsqDrawDtos;
    }

    @Override
    public void insertLotterySsqDraw(LotterySsqDrawDto dto) {
        LotterySsqDrawEntity entity = BeanUtils.copyBean(dto, LotterySsqDrawEntity.class);
        lotterySsqDrawMapper.insert(entity);
    }

    @Override
    public void updateLotterySsqDraw(LotterySsqDrawDto dto) {
        Long id = dto.getId();
        LotterySsqDrawEntity entity = lotterySsqDrawMapper.selectById(id);
        Assert.isTrue(!ObjectUtils.isEmpty(entity), "update object is null:" + id);
        //这里可以加逻辑
        BeanUtils.copyBean(dto, entity);
        lotterySsqDrawMapper.updateById(entity);
    }

    @Override
    public void deleteLotterySsqDrawByIds(Long[] ids) {
        lotterySsqDrawMapper.deleteBatchIds(Arrays.asList(ids));
        ;
    }

    @Override
    public void deleteLotterySsqDrawById(Long id) {
        lotterySsqDrawMapper.deleteById(id);
    }

}
