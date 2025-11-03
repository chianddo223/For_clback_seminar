package com.example.clback_seminar.product.dto.req;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class CreatePostDto {
    private String productName;
    private int price;
    private int total_count;
    private String color; // red, blue, green으로 고정
}
