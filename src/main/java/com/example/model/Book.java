package com.example.model;

public class Book {
    private String title;
    private String genre;
    private String length;

    public Book(String title, String genre, String length){
        this.title = title;
        this.genre = genre;
        this.length = length;
    }

    public String getTitle(){
        return title;
    }

    public String getGenre(){
        return genre;
    }

    public String getLength(){
        return length;
    }

}
