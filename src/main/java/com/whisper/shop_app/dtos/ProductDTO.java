package com.whisper.shop_app.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 3, max = 200, message = "Tên sản phẩm phải từ 3 đến 200 ký tự")
    private String name;

    @Min(value = 0, message = "Giá sản phẩm phải lớn hơn hoặc bằng 0")
    private Float price;

    private String thumbnail;

    private String description;

    @JsonProperty("category_id") // Ánh xạ key "category_id" trong JSON vào biến categoryId
    private Long categoryId;
}