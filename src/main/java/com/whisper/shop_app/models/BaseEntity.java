package com.whisper.shop_app.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data// Lombok tự sinh Getter/Setter
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass // Báo cho JPA biết đây là lớp cha, không tạo bảng riêng
public class BaseEntity {
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist // Trước khi lưu vào DB, tự set thời gian tạo
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate // Trước khi update, tự set lại thời gian sửa
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}