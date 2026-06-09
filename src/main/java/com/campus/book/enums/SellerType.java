package com.campus.book.enums;

import lombok.Getter;

@Getter
public enum SellerType {
    STUDENT(1, "学生"),
    PLATFORM(2, "平台");

    private final Integer code;
    private final String description;

    SellerType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}