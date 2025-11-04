package com.example.recommendationservice.service.impl;

import com.example.recommendationservice.dto.CreateRecommendationRequest;
import com.example.recommendationservice.dto.UpdateRecommendationRequest;
import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.repository.RecommendationRepository;
import com.example.recommendationservice.service.facade.RecommendationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationRepository repository;

    public RecommendationServiceImpl(RecommendationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Recommendation createRecommendation(CreateRecommendationRequest request) {
        Recommendation rec = new Recommendation(
                request.getProductId(),
                request.getContent(),
                request.getAuthor(),
                request.getRate()
        );
        return repository.save(rec);
    }

    @Override
    public List<Recommendation> getAllRecommendations() {
        return repository.findAll();
    }

    @Override
    public Optional<Recommendation> getRecommendationById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Recommendation> getRecommendationsByProductId(String productId) {
        return repository.findByProductId(productId);
    }

    @Override
    public Optional<Recommendation> updateRecommendation(Long id, UpdateRecommendationRequest request) {
        return repository.findById(id).map(r -> {
            r.setContent(request.getContent());
            r.setRate(request.getRate());
            return repository.save(r);
        });
    }

    @Override
    public void deleteRecommendation(Long id) {
        repository.deleteById(id);
    }
}