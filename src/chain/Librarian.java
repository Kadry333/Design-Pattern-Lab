package chain;
import library.Book;
import library.User;
public class Librarian extends Approver {

    @Override
    public void approve(User user, Book book) {
        System.out.println("Librarian checking request...");

        if (book.isAvailable()) {
            System.out.println("Librarian approved.");

            if (next != null) {
                next.approve(user, book);
            }
        } else {
            System.out.println("Librarian rejected. Book not available.");
        }
    }
}