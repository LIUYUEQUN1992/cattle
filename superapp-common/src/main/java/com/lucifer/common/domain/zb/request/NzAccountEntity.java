package com.lucifer.common.domain.zb.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lucifer.common.enums.AccountType;
import lombok.Data;

import java.util.Date;

@Data
@TableName("nz_account")
public class NzAccountEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String account;

    private String password;

    private String nickname;

    private AccountType accountType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}