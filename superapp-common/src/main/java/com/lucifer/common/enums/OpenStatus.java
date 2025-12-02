package com.lucifer.common.enums;

import lombok.Getter;

/**
 * 启用状态
 * 0未启用 1启用
 * @author lucifer
 */
@Getter
public enum OpenStatus {
    unOpen(0 , "未启用"), open(1 , "启用") ;

    private final Integer code;
    private final String info;

    OpenStatus(Integer code, String info) {
        this.code = code;
        this.info = info;
    }

}
