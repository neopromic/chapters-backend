package com.thejupiter.charpters.repository;

import com.thejupiter.charpters.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {


    @Query("SELECT b FROM Book b WHERE b.author.username = :username")
    List<Book> findByAuthorUsername(@Param("username") String username);

    List<Book> findByGenre(String genre);

    List<Book> findByStatus(String status);

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Book> findByTitleContaining(@Param("title") String title);
}