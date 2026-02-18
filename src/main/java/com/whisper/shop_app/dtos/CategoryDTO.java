package com.whisper.shop_app.dtos;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Data // Lombok sinh getter/setter
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {
    @NotEmpty(message = "Tên danh mục không được để trống")
    private String name;
}