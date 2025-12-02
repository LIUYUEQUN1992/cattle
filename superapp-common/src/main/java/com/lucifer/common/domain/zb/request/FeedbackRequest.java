package com.lucifer.common.domain.zb.request;

import com.lucifer.common.enums.FeedbackType;
import lombok.Data;

@Data
public class FeedbackRequest {

    /**
     * 反馈类型
     */
    private FeedbackType feedbackType;

    /**
     * 反馈描述（富文本）
     */
    private String feedbackDescription;

    /**
     * 设计作品ID（可为空，只有designerBug必填）
     */
    private Long designItemId;

    private Long feedbackUser;
}
