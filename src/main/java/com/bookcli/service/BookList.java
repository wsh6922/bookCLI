package com.bookcli.service;

import com.bookcli.domain.AudioBook;
import com.bookcli.domain.Book;
import com.bookcli.domain.Ebook;

import java.util.ArrayList;
import java.util.List;

public class BookList {

    private Long bookId;

    private final List<Book> bookList;

    public BookList() {
        this.bookList = new ArrayList<>();
        this.bookId = 0L;
    }

    // 1. 오디오책 등록
    public Book addAudioBook(String author, String title, Long price, String narration) {
        ++bookId;
        // Book book = new Book(bookId, author, title, price);
        Book book = new AudioBook(bookId, author, title, price, narration);
        bookList.add(book);
        return book;
    }

    // 2. 전자책 등록
    public Book addEBook(String author, String title, Long price, Long fileSize) {
        ++bookId;
        Book book = new Ebook(bookId, author, title, price, fileSize);
        bookList.add(book);
        return book;
    }

    // 3. id 기반 책 검색
    public Book findBookById(Long id) {
        for (Book book : bookList) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    // 4. 책 목록 조회
    public List<Book> getAllBook() {
        return bookList;
    }

    // 5. id, 수정 내용 기반 책 수정
    public Book modifyBook(Long id, String author, String title, Long price) {
        // id 기반 책 검색
        Book book = findBookById(id);

        book.setAuthor(author);
        book.setTitle(title);
        book.setPrice(price);
        return book;
    }

    // 6. id 기반 책 삭제
    public boolean deleteBook(Long id) {
        // id 기반 책 검색
        Book book = findBookById(id);
        if (book != null) {
            // remove(int index)기반 삭제가 아닌 remove(Object o) 기반 삭제
            bookList.remove(book);
            return true;
        }
        return false;
    }
}