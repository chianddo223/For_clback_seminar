package com.example.clback_seminar.product.contoller;

import com.example.clback_seminar.product.dto.req.CreatePostDto;
import com.example.clback_seminar.product.dto.req.UpdateCountByColorDto;
import com.example.clback_seminar.product.dto.res.ColorCountDtoList;
import com.example.clback_seminar.product.dto.res.ReadAllProductDto;
import com.example.clback_seminar.product.dto.res.ReadOneProductDto;
import com.example.clback_seminar.product.service.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public void create(@RequestBody CreatePostDto createPostDto){
        productService.create(createPostDto);
    }

    @GetMapping("/{productId}")
    public ReadOneProductDto readOneProduct(@PathVariable Long productId){
        return productService.readOneProduct(productId);
    }

    @GetMapping()
    public ReadAllProductDto readAllProduct(){
        return productService.readAllProduct();
    }

    @PostMapping("/update")
    @Transactional
    public void updateProduct(UpdateCountByColorDto updateCountByColorDto){
        productService.updateProduct(updateCountByColorDto);
    }

    @GetMapping("/allColorCount")
    public ColorCountDtoList allColorCount(){
        return productService.allColorCount();
    }
}
