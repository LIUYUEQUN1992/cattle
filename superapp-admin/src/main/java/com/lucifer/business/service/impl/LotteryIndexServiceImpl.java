package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryIndexService;
import com.lucifer.common.domain.business.LotteryKl8DrawEntity;
import com.lucifer.common.domain.business.LotteryQlcDrawEntity;
import com.lucifer.common.domain.business.LotterySdDrawEntity;
import com.lucifer.common.domain.business.LotterySsqDrawEntity;
import com.lucifer.common.domain.business.dto.*;
import com.lucifer.common.domain.business.mapper.LotteryKl8DrawMapper;
import com.lucifer.common.domain.business.mapper.LotteryQlcDrawMapper;
import com.lucifer.common.domain.business.mapper.LotterySdDrawMapper;
import com.lucifer.common.domain.business.mapper.LotterySsqDrawMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LotteryIndexServiceImpl implements LotteryIndexService {

    private final LotterySsqDrawMapper lotterySsqDrawMapper;
    private final LotterySdDrawMapper lotterySdDrawMapper;
    private final LotteryKl8DrawMapper lotteryKl8DrawMapper;
    private final LotteryQlcDrawMapper lotteryQlcDrawMapper;


    @Override
    public LotteryLatelyDto selectLotteryLately() {
        LotterySsqDrawDto lotterySsqDrawDto = lotterySsqDrawMapper.selectJoinOne(LotterySsqDrawDto.class, MPJWrappers.<LotterySsqDrawEntity>lambdaJoin().orderByDesc(LotterySsqDrawEntity::getDrawDate).last("LIMIT 1"));
        LotterySdDrawDto lotterySdDrawDto = lotterySdDrawMapper.selectJoinOne(LotterySdDrawDto.class, MPJWrappers.<LotterySdDrawEntity>lambdaJoin().orderByDesc(LotterySdDrawEntity::getDrawDate).last("LIMIT 1"));
        LotteryKl8DrawDto lotteryKl8DrawDto = lotteryKl8DrawMapper.selectJoinOne(LotteryKl8DrawDto.class, MPJWrappers.<LotteryKl8DrawEntity>lambdaJoin().orderByDesc(LotteryKl8DrawEntity::getDrawDate).last("LIMIT 1"));
        LotteryQlcDrawDto lotteryQlcDrawDto = lotteryQlcDrawMapper.selectJoinOne(LotteryQlcDrawDto.class, MPJWrappers.<LotteryQlcDrawEntity>lambdaJoin().orderByDesc(LotteryQlcDrawEntity::getDrawDate).last("LIMIT 1"));
        return new LotteryLatelyDto(lotterySsqDrawDto, lotterySdDrawDto, lotteryKl8DrawDto, lotteryQlcDrawDto);
    }
}
