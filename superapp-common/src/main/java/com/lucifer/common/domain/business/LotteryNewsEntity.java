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
@TableName("`lottery_news`")
public class LotteryNewsEntity {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    private String title;//资讯标题

    private Date publishDate;//发布日期

    private Long readCount;//已读数

    private String mainImage;//主图URL

    private Date createdAt;//记录创建时间

    private Date updatedAt;//记录更新时间

    private String content;//文本域内容

}
