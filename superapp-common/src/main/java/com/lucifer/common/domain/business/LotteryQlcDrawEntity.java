package com.lucifer.common.domain.business;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Date;


@Data
@ToString
@Accessors(chain = true)
@EqualsAndHashCode
@TableName("`lottery_qlc_draw`")
public class LotteryQlcDrawEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String lotteryNo;//彩票期号

    private Date drawDate;//开奖日期

    private String jackpot;//奖池金额

    private String winningNumbers;//中奖号码

    private String sales;//本期彩票销量

    private Date createdAt;//记录创建时间

    private Date updatedAt;//记录更新时间

    private String content;

}
