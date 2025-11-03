package com.example.clback_seminar.product.dto.res;

import lombok.*;

import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class ReadAllProductDto {
    private List<ReadOneProductDto> readOneProductDtoList;
}
