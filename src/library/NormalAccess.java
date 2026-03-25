package library;
public class NormalAccess implements AccessStrategy {
    @Override
    public void access(User user, Book book) {
        System.out.println("Access denied. Upgrade to premium to read " + book.getTitle());
    }
}