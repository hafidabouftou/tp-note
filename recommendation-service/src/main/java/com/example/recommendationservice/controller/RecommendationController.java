package com.example.recommendationservice.controller;

import com.example.recommendationservice.dto.CreateRecommendationRequest;
import com.example.recommendationservice.dto.UpdateRecommendationRequest;
import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.service.facade.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(RecommendationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Recommendation> createRecommendation(@Valid @RequestBody CreateRecommendationRequest request) {
        return ResponseEntity.ok(service.createRecommendation(request));
    }

    @GetMapping
    public ResponseEntity<List<Recommendation>> getAllRecommendations() {
        return ResponseEntity.ok(service.getAllRecommendations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recommendation> getRecommendationById(@PathVariable Long id) {
        return service.getRecommendationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Recommendation>> getRecommendationsByProductId(@PathVariable String productId) {
        return ResponseEntity.ok(service.getRecommendationsByProductId(productId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recommendation> updateRecommendation(@PathVariable Long id,
                                                               @Valid @RequestBody UpdateRecommendationRequest request) {
        return service.updateRecommendation(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecommendation(@PathVariable Long id) {
        service.deleteRecommendation(id);
        return ResponseEntity.noContent().build();
    }
}