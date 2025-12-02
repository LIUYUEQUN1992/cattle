package com.lucifer.common.domain.zb;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("zb_work")
public class ZbWork {
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String workId;
    private String workName;
    private String copyId;//可以为空
    private String gqImg;//高清图片


    private LocalDateTime createTime;
    private Long createUser;
    private String coverUrl;
    private Boolean isDelete;
    private Boolean isOpen;
    private Boolean isAudit;
    private Integer loveCount;
}
