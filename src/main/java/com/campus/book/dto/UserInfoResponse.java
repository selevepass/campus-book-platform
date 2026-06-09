package com.campus.book.dto;

import com.campus.book.enums.UserRole;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserInfoResponse {
    private Long id;
    private String username;
    private String email;
    private String phone;
    private String studentId;
    private String nickname;
    private String avatar;
    private UserRole role;
    private Integer teacherVerified;
    private String campus;
    private BigDecimal balance;
    private LocalDateTime createdAt;
}