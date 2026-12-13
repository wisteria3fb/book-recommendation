package com.example;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Book;
import com.example.model.BookSearchCriteria;
import com.example.repository.BookRepository;

public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    // テストデータ
    public InMemoryBookRepository() {
        books.add(new Book("小説1", List.of(), "小説の紹介", 120,
         null, null, List.of("小説"), null));
        books.add(new Book("小説2", List.of(), "小説の紹介", 300,
         null, null, List.of("小説"), null));
        books.add(new Book("小説3", List.of(), "小説の紹介", 500, 
        null, null, List.of("小説"), null));
        books.add(new Book("漫画1", List.of(), "漫画の紹介", 150,
            null, null, List.of("漫画"), null));
        books.add(new Book("漫画2", List.of(), "漫画の紹介", 450,
            null, null, List.of("漫画"), null));
        books.add(new Book("ビジネス書", List.of(), "ビジネス書の紹介", 250,
            null, null, List.of("ビジネス書"), null));
    }
    
    @Override 
    public List<Book> search(BookSearchCriteria criteria){
        return books;
    }

}


