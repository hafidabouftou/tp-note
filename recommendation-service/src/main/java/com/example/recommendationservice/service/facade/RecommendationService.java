package com.example.recommendationservice.service.facade;

import com.example.recommendationservice.dto.CreateRecommendationRequest;
import com.example.recommendationservice.dto.UpdateRecommendationRequest;
import com.example.recommendationservice.model.Recommendation;

import java.util.List;
import java.util.Optional;

public interface RecommendationService {

    Recommendation createRecommendation(CreateRecommendationRequest request);

    List<Recommendation> getAllRecommendations();

    Optional<Recommendation> getRecommendationById(Long id);

    List<Recommendation> getRecommendationsByProductId(String productId);

    Optional<Recommendation> updateRecommendation(Long id, UpdateRecommendationRequest request);

    void deleteRecommendation(Long id);
}