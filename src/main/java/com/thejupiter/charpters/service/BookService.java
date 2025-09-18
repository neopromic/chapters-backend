package com.thejupiter.charpters.service;

import com.thejupiter.charpters.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book save(Book book);
    void deleteById(Long id);
    Book updateBook(Long id, Book bookDetails);
}