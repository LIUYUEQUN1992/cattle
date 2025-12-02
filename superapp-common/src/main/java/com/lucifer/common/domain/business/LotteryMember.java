package com.lucifer.common.domain.business;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("lottery_member")
public class LotteryMember {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String openid;

    private String sessionKey;

    private String nickname;

    private String avatarUrl;

    private Integer gender;

    private String phone;

    @TableField(fill = FieldFill.INSERT)
    private Date registerTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date lastLoginTime;

    private Integer status;

    private BigDecimal fb;

    private Long parentId;

}
