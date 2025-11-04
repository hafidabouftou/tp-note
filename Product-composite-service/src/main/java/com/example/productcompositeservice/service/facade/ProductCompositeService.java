package com.example.productcompositeservice.service.facade;

import com.example.productcompositeservice.controller.dto.response.ProductCompositeResponseDto;

public interface ProductCompositeService {
    ProductCompositeResponseDto getProductComposite(Long productId);
}