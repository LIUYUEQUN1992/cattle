package com.lucifer.common.domain.zb;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.lucifer.common.enums.FeedbackType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("zb_feedback")
public class ZbFeedbackEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 反馈类型
     */
    private FeedbackType feedbackType;

    /**
     * 反馈描述（富文本）
     */
    private String feedbackDescription;

    /**
     * 反馈时间
     */
    private LocalDateTime feedbackTime;

    /**
     * 反馈用户
     */
    private Long feedbackUser;

    /**
     * 设计作品ID，仅当 feedbackType = designerBug 时有值
     */
    private Long designItemId;
}
