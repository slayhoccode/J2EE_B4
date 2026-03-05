package com.example.b4.b4.model;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Product {
    private int id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name; 
    
    @Length(min = 0, max = 200, message = "Tên hình ảnh không vượt quá 200 kí tự")
    private String image;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1, message = "Giá sản phẩm phải lớn hơn 1")
    @Max(value = 1000000000, message = "Giá sản phẩm phải nhỏ hơn 1 tỷ")
    private long price;

    private Category category = new Category();
}
