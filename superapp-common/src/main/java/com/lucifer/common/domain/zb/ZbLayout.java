package com.lucifer.common.domain.zb;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`zb_layout`")
public class ZbLayout {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    private String label;
    private String value;
    private String url;
}
