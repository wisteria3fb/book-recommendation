package com.example;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Book;

public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    // テストデータ
    public InMemoryBookRepository() {
        books.add(new Book("小説1", "小説", "普通"));
        books.add(new Book("小説2", "小説", "長い"));
        books.add(new Book("小説3", "小説", "短い"));
        books.add(new Book("漫画1", "漫画", "普通"));
        books.add(new Book("漫画2", "漫画", "長い"));
        books.add(new Book("ビジネス書", "ビジネス書", "普通"));
    }
    
    @Override 
    public List<Book> findAll(){
        return books;
    }

}


