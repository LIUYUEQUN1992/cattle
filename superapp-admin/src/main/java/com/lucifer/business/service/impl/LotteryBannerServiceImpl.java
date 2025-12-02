package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.common.domain.business.mapper.LotteryBannerMapper;
import com.lucifer.business.service.LotteryBannerService;
import com.lucifer.common.domain.business.LotteryBannerEntity;
import com.lucifer.common.domain.business.dto.LotteryBannerDto;
import com.lucifer.common.domain.business.query.LotteryBannerQuery;
import com.lucifer.common.utils.bean.BeanUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryBannerServiceImpl implements LotteryBannerService {

    private final LotteryBannerMapper lotteryBannerMapper;

    @Override
    public LotteryBannerDto selectLotteryBannerById(Long id) {
        return lotteryBannerMapper.selectJoinOne(LotteryBannerDto.class,
                MPJWrappers.<LotteryBannerEntity>lambdaJoin().selectAll(LotteryBannerEntity.class).eq(LotteryBannerEntity::getId, id));
    }

    @Override
    public List<LotteryBannerDto> selectLotteryBannerList(LotteryBannerQuery query) {
        return lotteryBannerMapper.selectJoinList(
                LotteryBannerDto.class,
                MPJWrappers.<LotteryBannerEntity>lambdaJoin().selectAll(LotteryBannerEntity.class)
        );
    }

    @Override
    public void insertLotteryBanner(LotteryBannerDto dto) {
        LotteryBannerEntity entity = BeanUtils.copyBean(dto, LotteryBannerEntity.class);
        lotteryBannerMapper.insert(entity);
    }

    @Override
    public void updateLotteryBanner(LotteryBannerDto dto) {
        Long id = dto.getId();
        LotteryBannerEntity entity = lotteryBannerMapper.selectById(id);
        Assert.isTrue(!ObjectUtils.isEmpty(entity), "update object is null:" + id);
        //这里可以加逻辑
        BeanUtils.copyBean(dto, entity);
        lotteryBannerMapper.updateById(entity);
    }

    @Override
    public void deleteLotteryBannerByIds(Long[] ids) {
        lotteryBannerMapper.deleteBatchIds(Arrays.asList(ids));
        ;
    }

    @Override
    public void deleteLotteryBannerById(Long id) {
        lotteryBannerMapper.deleteById(id);
    }

}
