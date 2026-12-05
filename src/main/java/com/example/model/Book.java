
package com.example.model;

import java.util.List;
import java.util.Objects;

/**
 * 書籍情報を表すクラス
 * Book
 */
public class Book {

    private final String title;
    private final List<String> authors;
    private final String description;
    private final Integer pageCount;
    private final String isbn13;
    private final String isbn10;
    private final List<String> categories;
    private final String infoLink;

    /**
     * 書籍情報を生成する。
     * @param title //書籍のタイトル
     * @param authors //著者
     * @param description //内容紹介
     * @param pageCount //ページ数
     * @param isbn13 //isbn
     * @param isbn10 //isbn
     * @param categories //APIから返ってくるカテゴリ情報
     * @param infoLink //書籍の詳細情報へのURL
     *
     * @throws NullPointerException 必須項目がnullの場合
     * @throws IllegalArgumentException 値が許容範囲外の場合
     */
    public Book(
            String title,
            List<String> authors,
            String description,
            Integer pageCount,
            String isbn13,
            String isbn10,
            List<String> categories,
            String infoLink
        ) {

        this.title = Objects.requireNonNull(title);

        if (title.isBlank()) {
            throw new IllegalArgumentException("タイトルを空にすることはできません。");
        }

        this.authors = validateList(authors, "著者");
        this.categories = validateList(categories, "カテゴリ");

        if (pageCount != null && pageCount < 1) {
            throw new IllegalArgumentException("ページ数は1以上でなければなりません。");
        }

        this.description = description;
        this.pageCount = pageCount;
        this.isbn13 = isbn13;
        this.isbn10 = isbn10;
        this.infoLink = infoLink;
    }

    private static List<String> validateList(List<String> values, String fieldName) {
        Objects.requireNonNull(values, fieldName + "リストは必須です。");

        for (String value : values) {
            Objects.requireNonNull(value);
            if (value.isBlank()) {
                throw new IllegalArgumentException(fieldName + "に空の値は指定できません。");
            }
        }

        return List.copyOf(values);
    }

    public String getTitle() {
        return title;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getDescription() {
        return description;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public String getIsbn13() {
        return isbn13;
    }

    public String getIsbn10() {
        return isbn10;
    }

    public List<String> getCategories() {
        return categories;
    }

    public String getInfoLink() {
        return infoLink;
    }
}
