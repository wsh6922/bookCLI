package com.bookcli;

import com.bookcli.service.BookProgram;

import java.util.Scanner;

public class App {

    private BookProgram bookProgram;

    private final Scanner sc = new Scanner(System.in);

    public void run() {
        bookProgram = new BookProgram(sc);

        System.out.println("책 CLI 실행");
        System.out.println("---------------------------------");
        System.out.println("1. 등록 / 2. 목록 / 3. 수정 / 4. 삭제");
        System.out.println("---------------------------------");

        while (true) {

            System.out.print("명령: ");
            String command = sc.nextLine();

            switch (command) {

                case "종료" -> {
                    bookProgram.exit();
                    return;
                }
                case "등록" -> bookProgram.addBook();
                case "목록" -> bookProgram.getAllBook();
                case "수정" -> bookProgram.modifyBook();
                case "삭제" -> bookProgram.deleteBook();
                default -> {
                    System.out.println("존재하지 않는 명령어입니다.");
                    // return;
                }
            }
        }
    }
}
