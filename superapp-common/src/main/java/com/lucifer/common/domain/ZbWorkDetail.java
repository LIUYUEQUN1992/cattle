package com.lucifer.common.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("zb_work_detail")
public class ZbWorkDetail {
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String workId;

    private LocalDateTime createTime;
    private String infoJson;
}
