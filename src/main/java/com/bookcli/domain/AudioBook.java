package com.bookcli.domain;

public class AudioBook extends Book {

    private String narration;

    private final static String BOOK_TYPE = "Audio-Book";

    public AudioBook(Long id, String author, String title, Long price, String narration) {
        super(id, author, title, price);
        this.narration = narration;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getType() {
        return BOOK_TYPE;
    }

    @Override
    public String toString() {
        return super.toString() + " / " + getType() + " / " + "나레이션: " + narration;
    }
}
