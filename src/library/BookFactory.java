package library;
public class BookFactory {
    public static Book createBook(String type, String title) {
        switch (type) {
            case "EBOOK":
                return new EBook(title);
            case "PHYSICAL":
                return new PhysicalBook(title);
            case "HISTORICAL":
                return new HistoricalBook(title);
            default:
                return new Book(title);
        }
    }
}