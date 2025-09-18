package com.thejupiter.charpters.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Remova o authorName se estiver usando o relacionamento com User
    // private String authorName;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "author_id")
    private User author;

    private String description;
    private String imageUrl;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Chapter> chapters; // Corrigi o nome para "chapters" (sem o 'p')

    private String genre;
    private String status; // "IN_PROGRESS", "FINISHED", "PAUSED"
    private Integer totalChapters = 0;
    private Integer totalWords = 0;
    private Integer totalViews = 0;
    private Integer totalLikes = 0;

    // Método para atualizar a contagem de capítulos
    public void updateChapterCount() {
        if (this.chapters != null) {
            this.totalChapters = this.chapters.size();
        }
    }

    // Método para calcular o total de palavras
    public void calculateTotalWords() {
        this.totalWords = 0;
        if (this.chapters != null) {
            for (Chapter chapter : this.chapters) {
                if (chapter.getWordCount() != null) {
                    this.totalWords += chapter.getWordCount();
                }
            }
        }
    }
}