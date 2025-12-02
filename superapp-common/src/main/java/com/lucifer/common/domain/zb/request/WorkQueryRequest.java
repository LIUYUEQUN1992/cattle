package com.lucifer.common.domain.zb.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WorkQueryRequest {
    private String workId;

    /** 格式：yyyy-MM-dd HH:mm:ss */
    private LocalDateTime startTime;

    private LocalDateTime endTime;
}

