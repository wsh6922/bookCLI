package com.bookcli.domain;

public class Book {

    private Long id;
    private String author;
    private String title;
    private Long price;

    public Book(Long id, String author, String title, Long price) {
        this.id = id;
        this.author = author;
        this.title = title;
        this.price = price;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public Long getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return id + " / " + author + " / " + title + " / " + price;
    }
}
