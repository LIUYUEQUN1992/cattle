package com.lucifer.common.domain.zb.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lucifer.common.enums.AccountType;
import lombok.Data;

import java.util.Date;

@Data
public class NzAccountDto {

    private Long id;

    private String account;

    private String nickname;

    private AccountType accountType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}