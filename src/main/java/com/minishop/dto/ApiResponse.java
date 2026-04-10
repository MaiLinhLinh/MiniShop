package com.minishop.dto;

import java.util.HashMap;
import java.util.Map;

/**
 * Response wrapper chung cho tất cả API.
 * Dùng Map để linh hoạt thêm fields tuỳ từng endpoint.
 */
public class ApiResponse {

    /**
     * Tạo response thành công đơn giản.
     */
    public static Map<String, Object> success(String message) {
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("message", message);
        return res;
    }

    /**
     * Tạo response lỗi.
     */
    public static Map<String, Object> error(String errorMessage) {
        Map<String, Object> res = new HashMap<>();
        res.put("success", false);
        res.put("error", errorMessage);
        return res;
    }

    /**
     * Tạo response với data tuỳ chỉnh.
     */
    public static Map<String, Object> of(Object... keysAndValues) {
        if (keysAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Tham số phải là cặp key-value");
        }
        Map<String, Object> res = new HashMap<>();
        for (int i = 0; i < keysAndValues.length; i += 2) {
            res.put(keysAndValues[i].toString(), keysAndValues[i + 1]);
        }
        return res;
    }

    private ApiResponse() {}
}
