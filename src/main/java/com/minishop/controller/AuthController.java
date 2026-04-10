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

/**
 * Chức năng xác thực bằng Session.
 *
 * GET  /login  → Hướng dẫn đăng nhập
 * POST /login  → Xử lý đăng nhập, tạo session
 * GET  /logout → Huỷ session, đăng xuất
 */
@RestController
public class AuthController {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /**
     * GET /login - Trả về hướng dẫn cách đăng nhập qua API
     */
    @GetMapping("/login")
    public ResponseEntity<Map<String, Object>> loginPage() {
        return ResponseEntity.ok(ApiResponse.of(
                "message", "Để đăng nhập, gửi POST /login với body JSON: { \"username\": \"...\" }",
                "example", Map.of("username", "admin")
        ));
    }

    /**
     * POST /login - Xử lý đăng nhập
     * Body: { "username": "..." }
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody LoginRequest loginRequest,
            HttpServletRequest request) {

        String username = loginRequest.getUsername();

        // Validation: username không được rỗng hoặc null
        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error("Username không được để trống")
            );
        }

        username = username.trim();

        // Lưu thông tin vào session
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

    /**
     * GET /logout - Huỷ session, đăng xuất người dùng
     */
    @GetMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null) {
            // Chưa đăng nhập, vẫn trả về thành công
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
