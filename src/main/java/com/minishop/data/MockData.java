package com.minishop.data;

import java.util.List;
import java.util.Map;

/**
 * Mock data tĩnh thay thế database.
 * Chứa danh sách sản phẩm và user mẫu.
 */
public class MockData {

    /** Danh sách sản phẩm mẫu */
    public static final List<Map<String, Object>> PRODUCTS = List.of(
        Map.of("id", 1, "name", "Áo thun basic", "price", 150000, "category", "Áo"),
        Map.of("id", 2, "name", "Quần jean slim", "price", 350000, "category", "Quần"),
        Map.of("id", 3, "name", "Giày sneaker trắng", "price", 500000, "category", "Giày"),
        Map.of("id", 4, "name", "Mũ bucket", "price", 120000, "category", "Phụ kiện"),
        Map.of("id", 5, "name", "Áo hoodie", "price", 280000, "category", "Áo")
    );

    /** Danh sách user mẫu (dùng cho đăng nhập mở rộng nếu cần) */
    public static final List<Map<String, Object>> USERS = List.of(
        Map.of("id", 1, "username", "admin", "password", "admin123"),
        Map.of("id", 2, "username", "user1", "password", "pass123"),
        Map.of("id", 3, "username", "khach", "password", "khach456")
    );

    /** Theme hợp lệ */
    public static final List<String> VALID_THEMES = List.of("light", "dark");

    private MockData() {}
}
