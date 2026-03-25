package chain;

import library.Book;
import library.User;

public abstract class Approver {
    protected Approver next;

    public void setNext(Approver next) {
        this.next = next;
    }

    public abstract void approve(User user, Book book);
}