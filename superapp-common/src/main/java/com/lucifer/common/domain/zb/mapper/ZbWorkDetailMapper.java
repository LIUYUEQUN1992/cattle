package com.lucifer.common.domain.zb.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.lucifer.common.domain.ZbWorkDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ZbWorkDetailMapper extends MPJBaseMapper<ZbWorkDetail> {

    @Select("SELECT * FROM zb_work_detail WHERE work_id = #{workId} ORDER BY create_time DESC LIMIT 1")
    ZbWorkDetail findLatestWorkDetail(@Param("workId") String workId);
}
