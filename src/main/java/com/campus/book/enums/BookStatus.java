package com.campus.book.enums;

import lombok.Getter;

@Getter
public enum BookStatus {
    OFF_SHELF(0, "下架"),
    ON_SALE(1, "上架"),
    SOLD_OUT(2, "已售完");

    private final Integer code;
    private final String description;

    BookStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}