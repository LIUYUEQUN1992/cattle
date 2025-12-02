package com.lucifer.common.domain.business.query;

import lombok.Data;

@Data
public class LotteryWxLoginQuery {

    private String code;
    private String encryptedData;
    private String iv;
    private String inviterId;
    private String openid;

    private String nickName;
    private String avatarUrl;
    private Integer gender;

}
