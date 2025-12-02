package com.lucifer.common.domain.business.dto;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;


@Data
public class LotteryNewsDto {

    private Long id;//资讯ID

    private String title;//资讯标题

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date publishDate;//发布日期

    private Long readCount;//已读数

    private String mainImage;//主图URL

    private String content;//文本域内容


}
