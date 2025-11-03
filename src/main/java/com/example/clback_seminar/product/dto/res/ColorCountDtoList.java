package com.example.clback_seminar.product.dto.res;

import lombok.*;

import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class ColorCountDtoList {
    List<ColorCountDto> colorCountDtoList;


    @Getter @Setter
    @AllArgsConstructor @NoArgsConstructor @Builder
    public static class ColorCountDto {
        private String color;
        private int total_count;
    }
}
