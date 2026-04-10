package com.minishop.controller;

import com.minishop.dto.ApiResponse;
import com.minishop.dto.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
public class AuthController {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


    @GetMapping("/login")
    public ResponseEntity<Map<String, Object>> loginPage() {
        return ResponseEntity.ok(ApiResponse.of(
                "message", "Để đăng nhập, gửi POST /login với body JSON: { \"username\": \"...\" }",
                "example", Map.of("username", "admin")
        ));
    }


    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody LoginRequest loginRequest,
            HttpServletRequest request) {

        String username = loginRequest.getUsername();


        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error("Username không được để trống")
            );
        }

        username = username.trim();


        HttpSession session = request.getSession(true); // tạo session mới nếu chưa có
        session.setAttribute("username", username);
        session.setAttribute("loginTime", LocalDateTime.now().format(FORMATTER));
        session.setAttribute("profileVisitCount", 0);

        return ResponseEntity.ok(ApiResponse.of(
                "success", true,
                "message", "Đăng nhập thành công! Chào mừng " + username,
                "username", username,
                "sessionId", session.getId()
        ));
    }


    @GetMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null) {

            return ResponseEntity.ok(ApiResponse.of(
                    "success", true,
                    "message", "Bạn chưa đăng nhập. Truy cập /login để đăng nhập."
            ));
        }

        String username = (String) session.getAttribute("username");
        session.invalidate(); // xoá toàn bộ session

        return ResponseEntity.ok(ApiResponse.of(
                "success", true,
                "message", "Đã đăng xuất thành công. Tạm biệt, " + username + "!",
                "redirectTo", "/login"
        ));
    }
}
