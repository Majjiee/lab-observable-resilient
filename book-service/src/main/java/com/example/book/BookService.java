package com.example.book;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final PricingClient pricingClient;

    public BookService(BookRepository bookRepository, PricingClient pricingClient) {
        this.bookRepository = bookRepository;
        this.pricingClient = pricingClient;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        List<Book> books = bookRepository.findAll();
        books.forEach(book -> book.setPrice(pricingClient.getPrice(book.getId())));
        return books;
    }

    @Transactional
    public Book getBookById(Long id) {
        // Use standard findById for general read, or findWithLockingById if simulating
        // critical update path
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));

        Double price = pricingClient.getPrice(id);
        book.setPrice(price);

        return book;
    }

    @Transactional
    public Book createBook(Book book) {
        Book saved = bookRepository.save(book);
        saved.setPrice(pricingClient.getPrice(saved.getId()));
        return saved;
    }
}
