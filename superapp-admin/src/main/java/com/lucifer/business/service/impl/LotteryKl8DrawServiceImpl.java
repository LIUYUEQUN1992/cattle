package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryKl8DrawService;
import com.lucifer.common.domain.business.LotteryKl8DrawDetailEntity;
import com.lucifer.common.domain.business.LotteryKl8DrawEntity;
import com.lucifer.common.domain.business.LotteryKl8DrawDetailEntity;
import com.lucifer.common.domain.business.LotteryKl8DrawEntity;
import com.lucifer.common.domain.business.dto.LotteryKl8DrawDetailDto;
import com.lucifer.common.domain.business.dto.LotteryKl8DrawDto;
import com.lucifer.common.domain.business.dto.LotteryKl8DrawDetailDto;
import com.lucifer.common.domain.business.dto.LotteryKl8DrawDto;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawDetailMapper;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawMapper;
import com.lucifer.common.domain.business.query.LotteryKl8DrawQuery;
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
public class LotteryKl8DrawServiceImpl implements LotteryKl8DrawService {

    private final LotteryKl8DrawMapper lotteryKl8DrawMapper;
    private final LotteryKl8DrawDetailMapper lotteryKl8DrawDetailMapper;

    @Override
    public LotteryKl8DrawDto selectLotteryKl8DrawById(Long id) {
        LotteryKl8DrawDto lotteryKl8DrawDto = lotteryKl8DrawMapper.selectJoinOne(LotteryKl8DrawDto.class,
                MPJWrappers.<LotteryKl8DrawEntity>lambdaJoin().selectAll(LotteryKl8DrawEntity.class).eq(LotteryKl8DrawEntity::getId, id));
        if (!ObjectUtils.isEmpty(lotteryKl8DrawDto)){
            String lotteryNo = lotteryKl8DrawDto.getLotteryNo();
            List<LotteryKl8DrawDetailDto> lotteryKl8DrawDetailDtos = lotteryKl8DrawDetailMapper.selectJoinList(LotteryKl8DrawDetailDto.class,
                    MPJWrappers.<LotteryKl8DrawDetailEntity>lambdaJoin().selectAll(LotteryKl8DrawDetailEntity.class)
                            .eq(LotteryKl8DrawDetailEntity::getLotteryNo, lotteryNo));
            lotteryKl8DrawDto.setDrawDetailDtos(lotteryKl8DrawDetailDtos);
        }
        return lotteryKl8DrawDto;
    }

    @Override
    public List<LotteryKl8DrawDto> selectLotteryKl8DrawList(LotteryKl8DrawQuery query) {
        Map<String, Object> params = query.getParams();
        List<LotteryKl8DrawDto> lotteryKl8DrawDtos;
        if (ObjectUtils.isEmpty(params)) {
            lotteryKl8DrawDtos = lotteryKl8DrawMapper.selectJoinList(
                    LotteryKl8DrawDto.class,
                    MPJWrappers.<LotteryKl8DrawEntity>lambdaJoin().selectAll(LotteryKl8DrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotteryKl8DrawEntity::getLotteryNo, query.getLotteryNo())
            );
        } else {
            lotteryKl8DrawDtos = lotteryKl8DrawMapper.selectJoinList(
                    LotteryKl8DrawDto.class,
                    MPJWrappers.<LotteryKl8DrawEntity>lambdaJoin().selectAll(LotteryKl8DrawEntity.class)
                            .like(StringUtils.isNotEmpty(query.getLotteryNo()), LotteryKl8DrawEntity::getLotteryNo, query.getLotteryNo())
                            .between(LotteryKl8DrawEntity::getDrawDate, query.getParams().get("beginDrawDate"), query.getParams().get("endDrawDate"))
            );
        }
        if (!CollectionUtils.isEmpty(lotteryKl8DrawDtos)) {
            for (LotteryKl8DrawDto lotteryKl8DrawDto : lotteryKl8DrawDtos) {
                List<LotteryKl8DrawDetailDto> lotteryKl8DrawDetailDtos = lotteryKl8DrawDetailMapper.selectJoinList(LotteryKl8DrawDetailDto.class,
                        MPJWrappers.<LotteryKl8DrawDetailEntity>lambdaJoin().selectAll(LotteryKl8DrawDetailEntity.class)
                                .eq(LotteryKl8DrawDetailEntity::getLotteryNo, lotteryKl8DrawDto.getLotteryNo()));
                lotteryKl8DrawDto.setDrawDetailDtos(lotteryKl8DrawDetailDtos);
            }
        }
        return lotteryKl8DrawDtos;
    }
}
