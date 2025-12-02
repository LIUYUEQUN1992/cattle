package com.lucifer.common.domain.zb.request;


import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

@Data
public class RegisterRequest {
    @NotEmpty(message = "账号不能为空")
    private String account;
    @NotEmpty(message = "密码不能为空")
    private String password;
    //@NotEmpty(message = "确认密码不能为空")
    private String confirmPassword;
    //@NotBlank(message = "验证码不能为空")
    private String code; // 邮箱验证码
    private String token;
}
