
package com.example.model;

import java.util.Objects;

public class BookSearchCriteria {

    private BookGenre genre;
    private BookLength length;

    /**
     * 検索条件を生成する。
     *
     *
     * @param genre ジャンル
     * @param length 本の長さ
     * @throws NullPointerException 引数がnullの場合
     */
    public BookSearchCriteria(BookGenre genre, BookLength length) {
        this.genre = Objects.requireNonNull(genre);
        this.length = Objects.requireNonNull(length);
    }

    /**
     * ジャンルの名前を返します
     * @return ジャンルの名前を返す
     */
    public BookGenre getGenre() {
        return genre;
    }

    /**
     * 本の長さを返します
     * @return 本の長さを返す
     */
    public BookLength getLength() {
        return length;
    }
}
