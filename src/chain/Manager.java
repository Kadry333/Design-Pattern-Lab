package chain;
import library.Book;
import library.User;

public class Manager extends Approver {

    @Override
    public void approve(User user, Book book) {
        System.out.println("Manager checking request...");

        if (user.isPremium()) {
            System.out.println("Manager approved. Borrow successful.");
            book.borrowBook(user);
        } else {
            System.out.println("Manager rejected. Only premium users allowed.");
        }
    }
}