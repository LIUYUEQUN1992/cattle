package com.lucifer.common.domain.nz;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@TableName("nz_data")
public class NzData {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @NotEmpty(message = "类型标识不能为空")
    private String type;   // 类型标识

    @NotEmpty(message = "workId不能为空")
    private String workId;

    @NotEmpty(message = "data不能为空")
    private String data;

    private Date createTime;

    private Date updateTime;

    private Long createUser;
}
