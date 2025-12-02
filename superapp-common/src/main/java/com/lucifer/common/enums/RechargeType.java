package com.lucifer.common.enums;

import lombok.Getter;

/**
 * 流水发生场景（充值，提现，XX活动送，邀请获得等，具体根据枚举类）
 *
 * @author lucifer
 */
@Getter
public enum RechargeType {
    cz(0, "商户充值"), tx(1, "会员提现"), sd(2, "手动充值");//后续可以添加

    private final Integer code;
    private final String info;

    RechargeType(Integer code, String info) {
        this.code = code;
        this.info = info;
    }

}
