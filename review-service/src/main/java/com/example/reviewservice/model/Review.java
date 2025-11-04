package com.example.reviewservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "L'auteur est obligatoire")
    private String author;

    @NotBlank(message = "Le sujet est obligatoire")
    private String subject;

    @NotBlank(message = "Le contenu est obligatoire")
    private String content;

    @NotBlank(message = "L'identifiant du produit est obligatoire")
    private String productId;

    @NotNull(message = "La note est obligatoire")
    @Min(value = 0, message = "La note doit être >= 0")
    @Max(value = 100, message = "La note doit être <= 100")
    private Integer rate; // Note sur 100

    public Review() {}

    public Review(String author, String subject, String content, String productId, Integer rate) {
        this.author = author;
        this.subject = subject;
        this.content = content;
        this.productId = productId;
        this.rate = rate;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }
}