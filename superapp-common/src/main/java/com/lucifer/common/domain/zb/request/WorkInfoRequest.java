package com.lucifer.common.domain.zb.request;

import com.lucifer.common.domain.zb.dto.WorkInfoDto;
import lombok.Data;

@Data
public class WorkInfoRequest {

    private WorkInfoDto workInfo;

    private String infoJson;

    private String nickName;

}
