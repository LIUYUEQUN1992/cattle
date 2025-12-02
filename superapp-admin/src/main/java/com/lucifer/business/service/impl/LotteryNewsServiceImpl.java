package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryNewsService;
import com.lucifer.common.domain.business.LotteryNewsEntity;
import com.lucifer.common.domain.business.dto.LotteryNewsDto;
import com.lucifer.common.domain.business.mapper.LotteryNewsMapper;
import com.lucifer.common.domain.business.query.LotteryNewsQuery;
import com.lucifer.common.utils.bean.BeanUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.Date;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryNewsServiceImpl implements LotteryNewsService {

    private final LotteryNewsMapper lotteryNewsMapper;

    @Override
    public LotteryNewsDto selectLotteryNewsById(Long id) {
        return lotteryNewsMapper.selectJoinOne(LotteryNewsDto.class,
                MPJWrappers.<LotteryNewsEntity>lambdaJoin().selectAll(LotteryNewsEntity.class).eq(LotteryNewsEntity::getId, id));
    }

    @Override
    public List<LotteryNewsDto> selectLotteryNewsList(LotteryNewsQuery query) {
        return lotteryNewsMapper.selectJoinList(
                LotteryNewsDto.class,
                MPJWrappers.<LotteryNewsEntity>lambdaJoin().selectAll(LotteryNewsEntity.class)
//                        .selectAs(另外一个实体类::某个属性, LotteryNewsDto::某个需要映射到dto的属性)
//                        .leftJoin(另外一个实体类.class, 另外一个实体类::关联条件字段, LotteryNewsEntity::关联条件字段)
        );
    }

    @Override
    public void insertLotteryNews(LotteryNewsDto dto) {
        LotteryNewsEntity entity = BeanUtils.copyBean(dto, LotteryNewsEntity.class);
        entity.setPublishDate(new Date());
        lotteryNewsMapper.insert(entity);
    }

    @Override
    public void updateLotteryNews(LotteryNewsDto dto) {
        Long id = dto.getId();
        LotteryNewsEntity entity = lotteryNewsMapper.selectById(id);
        Assert.isTrue(!ObjectUtils.isEmpty(entity), "update object is null:" + id);
        //这里可以加逻辑
        BeanUtils.copyBean(dto, entity);
        lotteryNewsMapper.updateById(entity);
    }

    @Override
    public void deleteLotteryNewsByIds(Long[] ids) {
        lotteryNewsMapper.deleteBatchIds(Arrays.asList(ids));
    }

    @Override
    public void deleteLotteryNewsById(Long id) {
        lotteryNewsMapper.deleteById(id);
    }

}
