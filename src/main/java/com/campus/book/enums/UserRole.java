package com.campus.book.enums;

import lombok.Getter;

@Getter
public enum UserRole {
    STUDENT(0, "学生"),
    TEACHER(1, "教师"),
    OPERATOR(2, "运营"),
    ADMIN(3, "管理员");

    private final Integer code;
    private final String description;

    UserRole(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static UserRole getByCode(Integer code) {
        for (UserRole role : values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        return null;
    }
}