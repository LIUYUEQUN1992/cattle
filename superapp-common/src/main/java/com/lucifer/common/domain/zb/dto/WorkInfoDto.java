package com.lucifer.common.domain.zb.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class WorkInfoDto {
    private String workName;
    private String workId;
    private String  coverUrl;//可以为空
    private Boolean isDelete;
    private String copyId;//可以为空
    private String  infoJson;
    private Boolean isOpen;
    private Boolean isAudit;
    private Integer loveCount;
    private String gqImg;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
