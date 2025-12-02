package com.lucifer.common.enums;

/**
 * 限流类型
 *
 * @author lucifer
 */


import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public enum FeedbackType {
    subjectBug("subjectBug"),
    designerBug("designerBug"),
    suggest("suggest"),
    cooperation("cooperation"),
    other("other");

    @EnumValue // MyBatis-Plus会用这个注解的值存到数据库
    private final String value;

    FeedbackType(String value) {
        this.value = value;
    }

    /**
     * 获取所有枚举对象数组
     */
    public static FeedbackType[] getAllTypes() {
        return FeedbackType.values();
    }

    /**
     * 获取所有枚举的值（List<String>）
     */
    public static List<String> getAllTypeValues() {
        return Arrays.stream(FeedbackType.values())
                .map(FeedbackType::getValue)
                .collect(Collectors.toList());
    }
}

