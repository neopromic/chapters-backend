package com.thejupiter.charpters.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT") // Para textos longos
    private String content;

    private Integer chapterNumber;
    private LocalDateTime publishedDate;
    private Integer wordCount = 0;
    private Integer views = 0;
    private Integer likes = 0;

    // Relação com o livro (muitos capítulos pertencem a um livro)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;

    // Campos para controle de versão/rascunhos
    private Boolean isPublished = false;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (publishedDate == null && isPublished) {
            publishedDate = LocalDateTime.now();
        }
        calculateWordCount();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        calculateWordCount();
    }

    private void calculateWordCount() {
        if (content != null) {
            this.wordCount = content.split("\\s+").length;
        }
    }
}