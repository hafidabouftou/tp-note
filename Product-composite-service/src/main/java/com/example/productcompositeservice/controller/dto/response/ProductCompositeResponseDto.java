package com.example.productcompositeservice.controller.dto.response;

import com.example.productcompositeservice.controller.dto.ProductDto;
import com.example.productcompositeservice.controller.dto.RecommendationDto;
import com.example.productcompositeservice.controller.dto.ReviewDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductCompositeResponseDto {
    private ProductDto product;
    private List<ReviewDto> reviews;
    private List<RecommendationDto> recommendations;
}