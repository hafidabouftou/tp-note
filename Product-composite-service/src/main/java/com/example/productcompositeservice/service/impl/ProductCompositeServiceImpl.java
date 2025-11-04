package com.example.productcompositeservice.service.impl;

import com.example.productcompositeservice.client.CircuitProductFeignClient;
import com.example.productcompositeservice.client.CircuitRecommendationFeignClient;
import com.example.productcompositeservice.client.CircuitReviewFeignClient;
import com.example.productcompositeservice.controller.dto.ProductDto;
import com.example.productcompositeservice.controller.dto.RecommendationDto;
import com.example.productcompositeservice.controller.dto.ReviewDto;
import com.example.productcompositeservice.controller.dto.response.ProductCompositeResponseDto;
import com.example.productcompositeservice.service.facade.ProductCompositeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductCompositeServiceImpl implements ProductCompositeService {

    private final CircuitProductFeignClient productClient;
    private final CircuitReviewFeignClient reviewClient;
    private final CircuitRecommendationFeignClient recommendationClient;

    @Override
    public ProductCompositeResponseDto getProductComposite(Long productId) {
        log.info("Fetching composite data for product ID={}", productId);

        // Fetch product info
        ProductDto product = productClient.getProductById(productId);
        log.info("Fetched product: {}", product.getName());

        // Fetch reviews
        List<ReviewDto> reviews = reviewClient.getReviewsByProductId(productId);
        log.info("Fetched {} reviews for product ID={}", reviews.size(), productId);

        // Fetch recommendations
        List<RecommendationDto> recommendations = recommendationClient.getRecommendationsByProductId(productId);
        log.info("Fetched {} recommendations for product ID={}", recommendations.size(), productId);

        // Aggregate and return
        ProductCompositeResponseDto composite = new ProductCompositeResponseDto();
        composite.setProduct(product);
        composite.setReviews(reviews);
        composite.setRecommendations(recommendations);

        log.info("Successfully aggregated composite data for product ID={}", productId);
        return composite;
    }
}