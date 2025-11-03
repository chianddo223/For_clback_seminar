package com.example.clback_seminar.product.entitiy;

import com.example.clback_seminar.product.dto.req.CreatePostDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Getter @Builder
@AllArgsConstructor @NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private int price;
    private int total_count;
    private String color; // red, blue, green으로 고정

    private boolean isSellable;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime modifiedAt;

    public static Product toEntity(CreatePostDto createPostDto){
        Product product = Product.builder()
                .productName(createPostDto.getProductName())
                .price(createPostDto.getPrice())
                .total_count(createPostDto.getTotal_count())
                .color(createPostDto.getColor())
                .build();

        product.checkSellable();
        return product;
    }

    public void checkSellable(){
        this.isSellable = this.total_count > 0;
    }

    public void updateTotalCount(int total_count){
        this.total_count = total_count;
    }
}
