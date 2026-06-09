package com.campus.book.controller;

import com.campus.book.common.Result;
import com.campus.book.dto.LoginRequest;
import com.campus.book.dto.RegisterRequest;
import com.campus.book.dto.UserInfoResponse;
import com.campus.book.entity.User;
import com.campus.book.service.AuthService;
import com.campus.book.utils.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody RegisterRequest request) {
        User user = authService.register(request);
        return Result.success("注册成功", user);
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("tokenType", "Bearer");

        return Result.success("登录成功", data);
    }

    @GetMapping("/info")
    public Result<UserInfoResponse> getUserInfo(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        UserInfoResponse userInfo = authService.getUserInfo(userId);
        return Result.success(userInfo);
    }
}