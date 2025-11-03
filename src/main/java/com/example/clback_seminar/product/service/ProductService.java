package com.example.clback_seminar.product.service;

import com.example.clback_seminar.product.dto.req.CreatePostDto;
import com.example.clback_seminar.product.dto.req.UpdateCountByColorDto;
import com.example.clback_seminar.product.dto.res.ColorCountDtoList;
import com.example.clback_seminar.product.dto.res.ReadAllProductDto;
import com.example.clback_seminar.product.dto.res.ReadOneProductDto;
import com.example.clback_seminar.product.entitiy.Product;
import com.example.clback_seminar.product.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepo productRepo;

    public void create(CreatePostDto createPostDto){
        productRepo.save(Product.toEntity(createPostDto));
    }

    public ReadOneProductDto readOneProduct(Long productId){
        Product product = productRepo.findById(productId).orElseThrow();

        return ReadOneProductDto.toDto(product);
    }

    public ReadAllProductDto readAllProduct(){
        return new ReadAllProductDto(productRepo.findAll().stream().map(ReadOneProductDto::toDto).toList());
    }

    public void updateProduct(UpdateCountByColorDto updateCountByColorDto){
        productRepo.findByColor(updateCountByColorDto.getColor()).forEach(product -> {
            product.updateTotalCount(updateCountByColorDto.getCount());
        });
    }

    public ColorCountDtoList allColorCount() {
        List<String> colors = List.of("red", "blue", "green");

        List<ColorCountDtoList.ColorCountDto> list = colors.stream()
                .map(color -> {
                    int sum = productRepo.findByColor(color).stream()
                            .mapToInt(Product::getTotal_count)
                            .sum();
                    return ColorCountDtoList.ColorCountDto.builder()
                            .color(color)
                            .total_count(sum)
                            .build();
                })
                .toList();

        return new ColorCountDtoList(list);
    }
}
