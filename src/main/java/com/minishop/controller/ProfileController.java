package com.minishop.controller;

import com.minishop.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
public class ProfileController {

    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> profile(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        // Lấy thông tin từ session
        String username = (String) session.getAttribute("username");
        String loginTime = (String) session.getAttribute("loginTime");

        // Tăng bộ đếm lượt truy cập /profile
        int visitCount = (int) session.getAttribute("profileVisitCount");
        visitCount += 1;
        session.setAttribute("profileVisitCount", visitCount);

        return ResponseEntity.ok(ApiResponse.of(
                "username", username,
                "loginTime", loginTime,
                "profileVisitCount", visitCount,
                "message", "Đây là trang cá nhân của bạn"
        ));
    }
}
