package library;

import chain.*;
import adapter.*;


public class Main {
    public static void main(String[] args) {

        LibraryService AlexLibrary = LibraryService.getInstance();

        Book book1 = BookFactory.createBook("EBOOK", "Harry Potter");
        Book book2 = BookFactory.createBook("PHYSICAL", "Lord of the Rings");

        AlexLibrary.addBook(book1);
        AlexLibrary.addBook(book2);

        ExternalBook jsonBook = new ExternalBook(
                "Design Patterns",
                true,
                "Erich Gamma",
                1994
        );

        Book adaptedBook = BookAdapter.convert(jsonBook);
        AlexLibrary.addBook(adaptedBook);

        System.out.println("Adapted book added: " + adaptedBook.getTitle());

        User user = new User("John", true);

        Approver librarian = new Librarian();
        Approver manager = new Manager();

        librarian.setNext(manager);


        Book book = AlexLibrary.findBook("Harry Potter");

        if (book != null) {

       
            book.addObserver(user);

            librarian.approve(user, book);

            System.out.println("\n--- Returning Book ---");
            book.returnBook(); 

        } else {
            System.out.println("Book not found.");
        }
            LibraryFacade facade = new LibraryFacade();
facade.borrowBook("Design Patterns", user);
    }

}
