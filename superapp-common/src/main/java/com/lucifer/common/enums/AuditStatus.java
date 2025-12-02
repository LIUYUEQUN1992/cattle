package com.lucifer.common.enums;

import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 审核状态
 * (0未通过，1通过，2拒绝)
 *
 * @author lucifer
 */
@Getter
public enum AuditStatus {
    not(0, "未审核"), pass(1, "通过"), refuse(2, "拒绝");

    private final Integer code;
    private final String info;

    AuditStatus(Integer code, String info) {
        this.code = code;
        this.info = info;
    }

    public static List<Map<String, Object>> getEnums() {
        List<Map<String, Object>> enumsList = new ArrayList<>();
        for (AuditStatus status : AuditStatus.values()) {
            Map<String, Object> map = new HashMap<>();
            map.put("key", status.getCode());
            map.put("value", status.getInfo());
            enumsList.add(map);
        }
        return enumsList;
    }
}
