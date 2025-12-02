package com.lucifer.common.domain.business;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_event`")
public class LotteryEventEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String eventName;//活动名称

    private Long eventType;//活动类型

    private Date startTime;//活动开始时间

    private Date endTime;//活动结束时间

    private Long status;//活动状态

    private String description;//活动描述(文本域或者活动海报说明)

    private String prizeInfo;//奖品信息（JSON格式）

    private String rules;//活动规则

    private Date createdAt;//创建时间

    private Date updatedAt;//更新时间

    private String mainImg;//活动主图


}
