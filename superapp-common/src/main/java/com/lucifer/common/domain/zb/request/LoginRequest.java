package com.lucifer.common.domain.zb.request;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

@Data
public class LoginRequest {
    @NotBlank(message = "账号不能为空")
    @Email(message = "请输入正确的邮箱格式")
    private String account;

    @NotBlank(message = "密码不能为空")
    private String password;
}
