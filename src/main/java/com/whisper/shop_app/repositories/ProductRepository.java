package com.whisper.shop_app.repositories;

import com.whisper.shop_app.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);

    // Tìm tất cả sản phẩm có phân trang
    Page<Product> findAll(Pageable pageable);
}