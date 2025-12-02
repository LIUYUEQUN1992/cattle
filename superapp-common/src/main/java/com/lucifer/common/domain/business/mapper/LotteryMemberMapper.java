package com.lucifer.common.domain.business.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lucifer.common.domain.business.LotteryMember;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LotteryMemberMapper extends BaseMapper<LotteryMember> {
    boolean existsByOpenidAndPhoneNumberIsNotNull(String openid);
}
