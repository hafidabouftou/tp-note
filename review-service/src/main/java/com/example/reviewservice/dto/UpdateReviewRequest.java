package com.example.reviewservice.dto;

import jakarta.validation.constraints.*;

public class UpdateReviewRequest {

    @NotBlank(message = "Le sujet est obligatoire")
    private String subject;

    @NotBlank(message = "Le contenu est obligatoire")
    private String content;

    @NotNull(message = "La note est obligatoire")
    @Min(value = 0, message = "La note doit être >= 0")
    @Max(value = 100, message = "La note doit être <= 100")
    private Integer rate;

    // Getters & Setters
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }
}