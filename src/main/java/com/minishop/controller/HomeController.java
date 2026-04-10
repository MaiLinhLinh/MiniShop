package com.minishop.controller;

import com.minishop.data.MockData;
import com.minishop.dto.ApiResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Map;

/**
 * Trang chủ GET /
 * - Hiển thị trạng thái đăng nhập từ session
 * - Đọc theme từ cookie (mặc định "light")
 */
@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home(HttpServletRequest request) {

        // 1. Đọc theme từ cookie
        String theme = "light"; // mặc định
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            theme = Arrays.stream(cookies)
                    .filter(c -> "theme".equals(c.getName()))
                    .map(Cookie::getValue)
                    .filter(MockData.VALID_THEMES::contains)
                    .findFirst()
                    .orElse("light");
        }

        // 2. Kiểm tra session đăng nhập
        HttpSession session = request.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("username") != null;

        String message;
        if (loggedIn) {
            String username = (String) session.getAttribute("username");
            message = "Xin chào, " + username;
        } else {
            message = "Bạn chưa đăng nhập";
        }

        return ResponseEntity.ok(ApiResponse.of(
                "message", message,
                "theme", theme,
                "loggedIn", loggedIn
        ));
    }
}
