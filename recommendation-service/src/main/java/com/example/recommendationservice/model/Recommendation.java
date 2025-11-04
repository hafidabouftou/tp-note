package com.example.recommendationservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "recommendations")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "L'identifiant du produit est obligatoire")
    private String productId;

    @NotBlank(message = "Le contenu de la recommandation est obligatoire")
    private String content;

    @NotBlank(message = "L'auteur de la recommandation est obligatoire")
    private String author;

    @NotNull(message = "La note est obligatoire")
    @Min(value = 0, message = "La note doit être >= 0")
    @Max(value = 100, message = "La note doit être <= 100")
    private Integer rate;

    public Recommendation() {}

    public Recommendation(String productId, String content, String author, Integer rate) {
        this.productId = productId;
        this.content = content;
        this.author = author;
        this.rate = rate;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }
}