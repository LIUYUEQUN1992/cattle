package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryQlcDrawService;
import com.lucifer.common.domain.business.LotteryQlcDrawDetailEntity;
import com.lucifer.common.domain.business.LotteryQlcDrawEntity;
import com.lucifer.common.domain.business.dto.LotteryQlcDrawDetailDto;
import com.lucifer.common.domain.business.dto.LotteryQlcDrawDto;
import com.lucifer.common.domain.business.mapper.LotteryQlcDrawDetailMapper;
import com.lucifer.common.domain.business.mapper.LotteryQlcDrawMapper;
import com.lucifer.common.domain.business.query.LotteryQlcDrawQuery;
import com.lucifer.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Map;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryQlcDrawServiceImpl implements LotteryQlcDrawService {

    private final LotteryQlcDrawMapper lotteryQlcDrawMapper;
    private final LotteryQlcDrawDetailMapper lotteryQlcDrawDetailMapper;

    @Override
    public LotteryQlcDrawDto selectLotteryQlcDrawById(Long id) {
        return lotteryQlcDrawMapper.selectJoinOne(LotteryQlcDrawDto.class,
                MPJWrappers.<LotteryQlcDrawEntity>lambdaJoin().selectAll(LotteryQlcDrawEntity.class).eq(LotteryQlcDrawEntity::getId, id));
    }

    @Override
    public List<LotteryQlcDrawDto> selectLotteryQlcDrawList(LotteryQlcDrawQuery query) {
        Map<String, Object> params = query.getParams();
        List<LotteryQlcDrawDto> lotteryQlcDrawDtos;
        if (ObjectUtils.isEmpty(params)) {
            lotteryQlcDrawDtos = lotteryQlcDrawMapper.selectJoinList(
                    LotteryQlcDrawDto.class,
                    MPJWrappers.<LotteryQlcDrawEntity>lambdaJoin().selectAll(LotteryQlcDrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotteryQlcDrawEntity::getLotteryNo, query.getLotteryNo())
            );
        } else {
            lotteryQlcDrawDtos = lotteryQlcDrawMapper.selectJoinList(
                    LotteryQlcDrawDto.class,
                    MPJWrappers.<LotteryQlcDrawEntity>lambdaJoin().selectAll(LotteryQlcDrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotteryQlcDrawEntity::getLotteryNo, query.getLotteryNo())
                            .between(LotteryQlcDrawEntity::getDrawDate, query.getParams().get("beginDrawDate"), query.getParams().get("endDrawDate"))
            );
        }
        if (!CollectionUtils.isEmpty(lotteryQlcDrawDtos)) {
            for (LotteryQlcDrawDto lotteryQlcDrawDto : lotteryQlcDrawDtos) {
                List<LotteryQlcDrawDetailDto> lotteryQlcDrawDetailDtos = lotteryQlcDrawDetailMapper.selectJoinList(LotteryQlcDrawDetailDto.class,
                        MPJWrappers.<LotteryQlcDrawDetailEntity>lambdaJoin().selectAll(LotteryQlcDrawDetailEntity.class)
                                .eq(LotteryQlcDrawDetailEntity::getLotteryNo, lotteryQlcDrawDto.getLotteryNo()));
                lotteryQlcDrawDto.setDrawDetailDtos(lotteryQlcDrawDetailDtos);
            }
        }
        return lotteryQlcDrawDtos;
    }
}
