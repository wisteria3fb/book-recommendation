
package com.example;

import com.example.model.Book;
import com.example.BookRepository;

import java.util.List;
import java.util.stream.Collectors;

public class BookSearch {

    private final BookRepository bookRepository;

    public BookSearch(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> search(String genre, String length) {

        return bookRepository.findAll().stream()
                .filter(book -> book.getGenre().equals(genre))
                .filter(book -> book.getLength().equals(length))
                .collect(Collectors.toList());
    }
    
}
