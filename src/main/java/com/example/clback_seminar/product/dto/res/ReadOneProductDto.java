package com.example.clback_seminar.product.dto.res;

import com.example.clback_seminar.product.entitiy.Product;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class ReadOneProductDto {
    private String productName;
    private int price;
    private int total_count;
    private String color; // red, blue, green으로 고정
    private boolean isSellable;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss", timezone = "Asia/Seoul")
    private LocalDateTime createAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss", timezone = "Asia/Seoul")
    private LocalDateTime modifiedAt;

    public static ReadOneProductDto toDto(Product product){
        return ReadOneProductDto.builder()
                .productName(product.getProductName())
                .price(product.getPrice())
                .total_count(product.getTotal_count())
                .color(product.getColor())
                .isSellable(product.isSellable())
                .createAt(product.getCreatedAt())
                .modifiedAt(product.getModifiedAt()).build();
    }
}
