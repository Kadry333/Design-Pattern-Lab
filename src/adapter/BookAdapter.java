package adapter;

import library.Book;

public class BookAdapter {

    public static Book convert(ExternalBook externalBook) {

        Book book = new Book(externalBook.bookTitle);

        if (!externalBook.isBorrowable) {
            System.out.println("⚠ Book is not borrowable currently.");
        }


        return book;
    }
}