package library;
public class PremiumAccess implements AccessStrategy {
    @Override
    public void access(User user, Book book) {
        System.out.println(user.getName() + " has PREMIUM access to " + book.getTitle());
    }
}