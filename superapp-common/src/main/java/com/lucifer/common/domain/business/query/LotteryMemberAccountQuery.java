package com.lucifer.common.domain.business.query;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class LotteryMemberAccountQuery {

    private String mouthStr;

    private String memberId;

    private Boolean zc;//支出，收入

    private Integer status;//状态（0:未使用 1:已使用 2:已过期）

}
