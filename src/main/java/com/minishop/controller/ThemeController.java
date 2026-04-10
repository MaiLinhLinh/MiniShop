package com.minishop.controller;

import com.minishop.data.MockData;
import com.minishop.dto.ApiResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Quản lý theme bằng Cookie.
 * GET /set-theme/{theme}
 * - Chỉ chấp nhận "light" hoặc "dark"
 * - Cookie sống 10 phút (600 giây)
 */
@RestController
public class ThemeController {

    @GetMapping("/set-theme/{theme}")
    public ResponseEntity<Map<String, Object>> setTheme(
            @PathVariable String theme,
            HttpServletResponse response) {

        // Kiểm tra theme hợp lệ
        if (!MockData.VALID_THEMES.contains(theme)) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.error("Theme không hợp lệ. Chỉ chấp nhận: light hoặc dark")
            );
        }

        // Tạo và ghi cookie
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(600);      // 10 phút = 600 giây
        cookie.setPath("/");        // áp dụng toàn bộ ứng dụng
        cookie.setHttpOnly(true);   // bảo vệ, không cho JS đọc
        response.addCookie(cookie);

        return ResponseEntity.ok(ApiResponse.of(
                "success", true,
                "message", "Theme đã được thiết lập thành công",
                "theme", theme,
                "expireAfterSeconds", 600
        ));
    }
}
