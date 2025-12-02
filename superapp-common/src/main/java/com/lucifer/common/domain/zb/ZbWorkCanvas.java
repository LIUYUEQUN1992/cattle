package com.lucifer.common.domain.zb;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("zb_work_canvas")
public class ZbWorkCanvas {
    @TableId(value = "id", type = IdType.ASSIGN_ID)

    private Long id;

    private String workId;
    private String imgId;
    private String imgUrl;

    private Integer originalWidth;
    private Integer originalHeight;
    private Integer originalSize;

    private Integer editedWidth;
    private Integer editedHeight;
    private Double editedScale;

    private Integer posX;
    private Integer posY;
    private Integer zIndex;

    private Double edgeTop;
    private Double edgeRight;
    private Double edgeBottom;
    private Double edgeLeft;
    private Double rangeStart;
    private Double rangeEnd;

    private LocalDateTime createTime;
}
