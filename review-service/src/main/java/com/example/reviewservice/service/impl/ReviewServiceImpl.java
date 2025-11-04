package com.example.reviewservice.service.impl;

import com.example.reviewservice.dto.CreateReviewRequest;
import com.example.reviewservice.dto.UpdateReviewRequest;
import com.example.reviewservice.model.Review;
import com.example.reviewservice.repository.ReviewRepository;
import com.example.reviewservice.service.facade.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    public ReviewServiceImpl(ReviewRepository repository) {
        this.repository = repository;
    }

    @Override
    public Review createReview(CreateReviewRequest request) {
        Review review = new Review(
                request.getAuthor(),
                request.getSubject(),
                request.getContent(),
                request.getProductId(),
                request.getRate()
        );
        return repository.save(review);
    }

    @Override
    public List<Review> getAllReviews() {
        return repository.findAll();
    }

    @Override
    public Optional<Review> getReviewById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Review> getReviewsByProductId(String productId) {
        return repository.findByProductId(productId);
    }

    @Override
    public Optional<Review> updateReview(Long id, UpdateReviewRequest request) {
        return repository.findById(id).map(review -> {
            review.setSubject(request.getSubject());
            review.setContent(request.getContent());
            review.setRate(request.getRate());
            return repository.save(review);
        });
    }

    @Override
    public void deleteReview(Long id) {
        repository.deleteById(id);
    }
}