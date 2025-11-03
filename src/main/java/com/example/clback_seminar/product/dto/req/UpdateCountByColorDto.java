package com.example.clback_seminar.product.dto.req;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class UpdateCountByColorDto {
    private String color;
    private int count;
}
