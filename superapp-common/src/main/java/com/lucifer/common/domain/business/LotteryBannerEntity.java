package com.lucifer.common.domain.business;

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
@TableName("`lottery_banner`")
public class LotteryBannerEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String bannerImage;//$column.columnComment

}
