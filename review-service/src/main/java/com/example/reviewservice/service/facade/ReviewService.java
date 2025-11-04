package com.example.reviewservice.service.facade;

import com.example.reviewservice.dto.CreateReviewRequest;
import com.example.reviewservice.dto.UpdateReviewRequest;
import com.example.reviewservice.model.Review;

import java.util.List;
import java.util.Optional;

public interface ReviewService {

    Review createReview(CreateReviewRequest request);

    List<Review> getAllReviews();

    Optional<Review> getReviewById(Long id);

    List<Review> getReviewsByProductId(String productId);

    Optional<Review> updateReview(Long id, UpdateReviewRequest request);

    void deleteReview(Long id);
}