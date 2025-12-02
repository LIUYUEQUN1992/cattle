package com.lucifer.common.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户状态
 * 支付类型（0加密货币，1银行卡，2三方支付，3虚拟充值（对应平台手动））
 * @author lucifer
 */
@Getter
public enum CollectionType {
    virtual(0 , "加密货币"), bank(1 , "银行卡"), threePay(2 , "三方支付"),artificial(3 , "人工"), ;

    private final Integer code;
    private final String info;

    CollectionType(Integer code, String info) {
        this.code = code;
        this.info = info;
    }

    public static Object getCode(String keyWords){
        for (CollectionType collectionType : CollectionType.values()) {
            if (collectionType.getInfo().contains(keyWords)){
                return collectionType.getCode();
            }
        }
        return null;
    }

}
