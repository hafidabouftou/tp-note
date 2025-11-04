package com.example.recommendationservice.dto;

import jakarta.validation.constraints.*;

public class CreateRecommendationRequest {

    @NotBlank(message = "L'identifiant du produit est obligatoire")
    private String productId;

    @NotBlank(message = "Le contenu est obligatoire")
    private String content;

    @NotBlank(message = "L'auteur est obligatoire")
    private String author;

    @NotNull(message = "La note est obligatoire")
    @Min(value = 0, message = "La note doit être >= 0")
    @Max(value = 100, message = "La note doit être <= 100")
    private Integer rate;

    // Getters & Setters
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }
}