
package com.example;

import com.example.model.Book;
import com.example.model.BookLength;
import com.example.model.BookSearchCriteria;
import com.example.repository.BookRepository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class BookSearch {

    private final BookRepository bookRepository;

    public BookSearch(BookRepository bookRepository) {
        this.bookRepository = Objects.requireNonNull(bookRepository, "bookRepository must not be null");
    }

    public List<Book> search(BookSearchCriteria criteria) {
        Objects.requireNonNull(criteria, "criteria must not be null");

        BookLength length = criteria.getLength();
        String genre = criteria.getGenre().getDisplayName();

        return bookRepository.search(criteria).stream()
                .filter(book -> book.getCategories().contains(genre))
                .filter(book -> length.matches(book.getPageCount()))
                .toList();
    }
    
}
