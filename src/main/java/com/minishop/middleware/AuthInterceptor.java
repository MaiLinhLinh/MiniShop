package com.minishop.middleware;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Interceptor kiểm tra đăng nhập qua session.
 * Áp dụng cho các route cần bảo vệ (ví dụ: /profile).
 * Nếu chưa đăng nhập → redirect 302 về /login.
 */
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false); // không tạo session mới nếu chưa có

        boolean loggedIn = session != null
                && session.getAttribute("username") != null;

        if (!loggedIn) {
            response.sendRedirect("/login");
            return false; // dừng xử lý tiếp theo
        }

        return true; // tiếp tục vào controller
    }
}
