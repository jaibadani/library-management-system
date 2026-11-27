public class Book extends LibraryItem implements Borrowable {
    private final String authorName;

    public Book(String itemCode, String itemName, String authorName) {
        super(itemCode, itemName);
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getCategory() {
        return "BOOK";
    }

    public int getFinePerDay() {
        return 2;
    }
}
