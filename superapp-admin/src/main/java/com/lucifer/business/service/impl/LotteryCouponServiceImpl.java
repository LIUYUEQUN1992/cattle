package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryCouponService;
import com.lucifer.common.domain.business.LotteryCouponEntity;
import com.lucifer.common.domain.business.dto.LotteryCouponDto;
import com.lucifer.common.domain.business.mapper.LotteryCouponMapper;
import com.lucifer.common.domain.business.query.LotteryCouponQuery;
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
public class LotteryCouponServiceImpl implements LotteryCouponService {

    private final LotteryCouponMapper lotteryCouponMapper;

    @Override
    public LotteryCouponDto selectLotteryCouponById(Long id) {
        return lotteryCouponMapper.selectJoinOne(LotteryCouponDto.class,
                MPJWrappers.<LotteryCouponEntity>lambdaJoin().selectAll(LotteryCouponEntity.class).eq(LotteryCouponEntity::getId, id));
    }

    @Override
    public List<LotteryCouponDto> selectLotteryCouponList(LotteryCouponQuery query) {
        return lotteryCouponMapper.selectJoinList(
                LotteryCouponDto.class,
                MPJWrappers.<LotteryCouponEntity>lambdaJoin().selectAll(LotteryCouponEntity.class)
//                        .selectAs(另外一个实体类::某个属性, LotteryCouponDto::某个需要映射到dto的属性)
//                        .leftJoin(另外一个实体类.class, 另外一个实体类::关联条件字段, LotteryCouponEntity::关联条件字段)
        );
    }

    @Override
    public void insertLotteryCoupon(LotteryCouponDto dto) {
        LotteryCouponEntity entity = BeanUtils.copyBean(dto, LotteryCouponEntity.class);
        lotteryCouponMapper.insert(entity);
    }

    @Override
    public void updateLotteryCoupon(LotteryCouponDto dto) {
        Long id = dto.getId();
        LotteryCouponEntity entity = lotteryCouponMapper.selectById(id);
        Assert.isTrue(!ObjectUtils.isEmpty(entity), "update object is null:" + id);
        //这里可以加逻辑
        BeanUtils.copyBean(dto, entity);
        lotteryCouponMapper.updateById(entity);
    }

    @Override
    public void deleteLotteryCouponByIds(Long[] ids) {
        lotteryCouponMapper.deleteBatchIds(Arrays.asList(ids));
        ;
    }

    @Override
    public void deleteLotteryCouponById(Long id) {
        lotteryCouponMapper.deleteById(id);
    }

}
