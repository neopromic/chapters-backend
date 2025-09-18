package com.thejupiter.charpters.service;

import com.thejupiter.charpters.model.Book;
import com.thejupiter.charpters.model.User;
import com.thejupiter.charpters.repository.BookRepository;
import com.thejupiter.charpters.repository.UserRepository;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository; // Adicione isso

    public BookServiceImpl(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }


    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {

        // Para teste: definir um autor fixo (substitua por um ID real do seu banco)
        if (book.getAuthor() == null) {
            User author = new User();
            author.setId(1L); // Use um ID que existe no seu banco
            book.setAuthor(author);
        }


        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            User author = userRepository.findById(book.getAuthor().getId())
                    .orElseThrow(() -> new RuntimeException("Autor não encontrado"));
            book.setAuthor(author);
        }
        // Suas outras validações...
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new RuntimeException("Título do livro é obrigatório");
        }

        System.out.println("Livro salvo no banco de dados: " + book.getTitle());
        return bookRepository.save(book);
    }

    @Override
    public void deleteById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Livro não encontrado com ID: " + id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        if (bookDetails.getTitle() != null) {
            book.setTitle(bookDetails.getTitle());
        }
        if (bookDetails.getAuthor() != null) {
            book.setAuthor(bookDetails.getAuthor());
        }

        return bookRepository.save(book);
    }
}