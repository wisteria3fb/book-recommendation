package com.example.repository;

import java.util.List;

import com.example.model.Book;
import com.example.model.BookSearchCriteria;

public interface BookRepository {
    
    /**
     * 検索条件に該当する書籍を取得するインターフェース。
     *
     *
     * @param criteria 書籍検索条件
     * @return 検索結果
     * @throws IOException 通信に失敗した場合
     * @throws InterruptedException 通信が中断された場合
     */
    List<Book> search(BookSearchCriteria criteria);
}
