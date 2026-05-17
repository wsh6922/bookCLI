package com.bookcli.domain;

public class Ebook extends Book {

    private Long fileSize;

    private final static String BOOK_TYPE = "E-Book";

    public Ebook(Long id, String author, String title, Long price, Long fileSize) {
        super(id, author, title, price);
        this.fileSize = fileSize;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getType() {
        return BOOK_TYPE;
    }

    @Override
    public String toString() {
        return super.toString() + " / " + getType() + " / " + fileSize + "MB";
    }
}
