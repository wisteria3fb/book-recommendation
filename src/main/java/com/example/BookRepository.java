package com.example;

import java.util.List;

import com.example.model.Book;

public interface BookRepository {
    List<Book> findAll();
}