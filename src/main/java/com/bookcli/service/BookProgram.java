package com.bookcli.service;

import com.bookcli.global.Converter;
import com.bookcli.domain.Book;

import java.util.List;
import java.util.Scanner;

public class BookProgram {

    private final BookList bookList;

    private final Scanner scanner;

    public BookProgram(Scanner sc) {
        this.bookList = new BookList();
        this.scanner = sc;
    }

    // 책 등록 addBook()
    // Controller에 넘길 것을 생각한다면 반환타입이 달라져야 함
    public void addBook() {
        System.out.print("(1: 오디오책, 2: 전자책): ");
        String type = scanner.nextLine();

        switch (type) {
            case "1" -> addAudioBook();
            case "2" -> addEBook();
            default -> System.out.println("잘못된 책 종류입니다.");
        }
    }

    // 오디오책 등록 addAudioBook()
    public void addAudioBook() {
        System.out.print("저자: ");
        String author = scanner.nextLine();

        System.out.print("제목: ");
        String title = scanner.nextLine();

        System.out.print("가격: ");
        Long price = Converter.parseToLong(scanner.nextLine());

        System.out.print("나레이션: ");
        String narration = scanner.nextLine();

        Long id = bookList.addAudioBook(author, title, price, narration).getId();
        System.out.println(id + "번 책이 등록되었습니다.");
    }

    // 전자책 등록 addEBook()
    public void addEBook() {
        System.out.print("저자: ");
        String author = scanner.nextLine();

        System.out.print("제목: ");
        String title = scanner.nextLine();

        System.out.print("가격: ");
        Long price = Converter.parseToLong(scanner.nextLine());

        System.out.print("사이즈: ");
        Long fileSize = Converter.parseToLong(scanner.nextLine());

        Long id = bookList.addEBook(author, title, price, fileSize).getId();
        System.out.println(id + "번 책이 등록되었습니다.");
    }

    // 책 목록 조회 getAllBook()
    public void getAllBook() {
        System.out.println("번호 / 저자 / 제목 / 가격 / 나레이션 or 파일 사이즈");
        System.out.println("-----------------------");

        List<Book> allBook = bookList.getAllBook();
        for (Book book : allBook) {
            System.out.println(book.toString());
        }
    }

    // 책 수정 modifyBook()
    public void modifyBook() {
        System.out.print("수정할 책 번호 입력: ");
        Long id = Converter.parseToLong(scanner.nextLine());

        Book book = bookList.findBookById(id);

        if (book == null) {
            System.out.println(id + "번 책은 존재하지 않습니다.");
            return;
        }

        System.out.println("저자(기존): " + book.getAuthor());
        System.out.print("수정할 책 저자 입력: ");
        String author = scanner.nextLine();

        System.out.println("제목(기존): " + book.getTitle());
        System.out.print("수정할 책 제목 입력: ");
        String title = scanner.nextLine();

        System.out.println("가격(기존): " + book.getPrice());
        System.out.print("수정할 책 가격 입력: ");
        Long price = Converter.parseToLong(scanner.nextLine());

        Long modifyId = bookList.modifyBook(id, author, title, price).getId();
        System.out.println(modifyId + "번 책이 수정되었습니다.");
    }

    // 책 삭제 deleteBook()
    public void deleteBook() {
        System.out.print("삭제할 책 번호 입력: ");
        Long id = Converter.parseToLong(scanner.nextLine());

        if (bookList.deleteBook(id)) {
            System.out.println(id + "번 책이 삭제되었습니다.");
        } else {
            System.out.println(id + "번 책은 존재하지 않습니다.");
        }
    }

    public void exit() {
        System.out.println("책 CLI 종료");
    }
}