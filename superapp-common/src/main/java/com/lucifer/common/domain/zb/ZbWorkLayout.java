package com.lucifer.common.domain.zb;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("zb_work_layout")
public class ZbWorkLayout {
    @TableId(value = "id", type = IdType.ASSIGN_ID)

    private Long id;

    private String workId;
    private String label;
    private String value;
    private String url;
    private Boolean isActive;
    private LocalDateTime createTime;
}
