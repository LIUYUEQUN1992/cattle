package com.lucifer.business.service.impl;

import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryEventService;
import com.lucifer.common.domain.business.LotteryEventEntity;
import com.lucifer.common.domain.business.LotteryMember;
import com.lucifer.common.domain.business.dto.LotteryEventDto;
import com.lucifer.common.domain.business.mapper.LotteryEventMapper;
import com.lucifer.common.domain.business.mapper.LotteryMemberMapper;
import com.lucifer.common.domain.business.query.LotteryEventQuery;
import com.lucifer.common.utils.StringUtils;
import com.lucifer.common.utils.bean.BeanUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryEventServiceImpl implements LotteryEventService {

    private final LotteryEventMapper lotteryEventMapper;

    private final LotteryMemberMapper lotteryMemberMapper;

    @Override
    public LotteryEventDto selectLotteryEventById(Long id, String memberId) {
        if (StringUtils.isNotEmpty(memberId)) {
            //分享增加福币
            LotteryMember lotteryMember = lotteryMemberMapper.selectById(memberId);
            if (lotteryMember != null) {
                lotteryMember.setFb(lotteryMember.getFb().add(new BigDecimal(10)));
            }
            lotteryMemberMapper.updateById(lotteryMember);
        }
        return lotteryEventMapper.selectJoinOne(LotteryEventDto.class,
                MPJWrappers.<LotteryEventEntity>lambdaJoin().selectAll(LotteryEventEntity.class).eq(LotteryEventEntity::getId, id));
    }

    @Override
    public List<LotteryEventDto> selectLotteryEventList(LotteryEventQuery query) {
        Boolean isCy = query.getIsCy();
        if (isCy != null && isCy) {
            //这里后续加可参与逻辑，暂时所有用户都可以
            return lotteryEventMapper.selectJoinList(
                    LotteryEventDto.class,
                    MPJWrappers.<LotteryEventEntity>lambdaJoin().selectAll(LotteryEventEntity.class)
            );
        } else {
            return lotteryEventMapper.selectJoinList(
                    LotteryEventDto.class,
                    MPJWrappers.<LotteryEventEntity>lambdaJoin().selectAll(LotteryEventEntity.class)
            );
        }
    }

    @Override
    public void insertLotteryEvent(LotteryEventDto dto) {
        LotteryEventEntity entity = BeanUtils.copyBean(dto, LotteryEventEntity.class);
        lotteryEventMapper.insert(entity);
    }

    @Override
    public void updateLotteryEvent(LotteryEventDto dto) {
        Long id = dto.getId();
        LotteryEventEntity entity = lotteryEventMapper.selectById(id);
        Assert.isTrue(!ObjectUtils.isEmpty(entity), "update object is null:" + id);
        //这里可以加逻辑
        BeanUtils.copyBean(dto, entity);
        lotteryEventMapper.updateById(entity);
    }

    @Override
    public void deleteLotteryEventByIds(Long[] ids) {
        lotteryEventMapper.deleteBatchIds(Arrays.asList(ids));
        ;
    }

    @Override
    public void deleteLotteryEventById(Long id) {
        lotteryEventMapper.deleteById(id);
    }

}
