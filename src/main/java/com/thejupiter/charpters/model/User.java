package com.thejupiter.charpters.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "app_user") // ← SOLUÇÃO: Renomear a tabela para evitar conflito
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String passwordHash;
    private String bio;
    private String profilePictureUrl;
    private LocalDateTime joinDate;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books;

    private Integer totalBooks = 0;
    private Integer totalWords = 0;
    private Integer totalFollowers = 0;

    @PrePersist
    protected void onCreate() {
        joinDate = LocalDateTime.now();
    }
}