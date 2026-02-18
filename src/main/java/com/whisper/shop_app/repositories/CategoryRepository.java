package com.whisper.shop_app.repositories;

import com.whisper.shop_app.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface    CategoryRepository extends JpaRepository<Category, Long> {
    // Nếu muốn tìm theo tên, chỉ cần khai báo hàm:
    // List<Category> findByName(String name);
}