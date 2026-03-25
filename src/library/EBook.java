package library;
public class EBook extends Book{

    public EBook(String title) {
        super(title);
    }

    @Override
    public void borrowBook(User user) {
        AccessStrategy strategy;

        if (user.isPremium()) {
            strategy = new PremiumAccess();
        } else {
            strategy = new NormalAccess();
        }

        strategy.access(user, this);

    }
}
