package com.campus.book.enums;

import lombok.Getter;

@Getter
public enum ConditionLevel {
    BRAND_NEW(1, "全新"),
    LIKE_NEW(2, "九成新"),
    GOOD(3, "八成新"),
    FAIR(4, "七成新及以下");

    private final Integer code;
    private final String description;

    ConditionLevel(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static ConditionLevel getByCode(Integer code) {
        for (ConditionLevel level : values()) {
            if (level.getCode().equals(code)) {
                return level;
            }
        }
        return null;
    }
}