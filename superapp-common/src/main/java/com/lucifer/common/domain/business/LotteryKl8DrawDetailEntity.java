package com.lucifer.common.domain.business;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_kl8_draw_detail`")
public class LotteryKl8DrawDetailEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String lotteryNo;//彩票期号（关联 lottery_draw 表）

    private Integer nums;//选号个数

    private String prizeLevel;//奖项等级（如 选几中几）

    private Integer winningCount;//全国中奖总注数

    private String prizeAmount;//单注中奖金额

    private Date createdAt;//记录创建时间

    private Date updatedAt;//记录更新时间

}
