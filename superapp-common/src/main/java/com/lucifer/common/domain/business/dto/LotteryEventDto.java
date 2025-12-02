package com.lucifer.common.domain.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;


@Data
public class LotteryEventDto {

    private Long id;//活动ID

    private String eventName;//活动名称

    private Long eventType;//活动类型

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date startTime;//活动开始时间

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endTime;//活动结束时间

    private Long status;//活动状态

    private String description;//活动描述(文本域或者活动海报说明)

    private String prizeInfo;//奖品信息（JSON格式）

    private String rules;//活动规则

    private String mainImg;//活动主图

    private Boolean isCy = true;//是否可参与（默认true）


}
