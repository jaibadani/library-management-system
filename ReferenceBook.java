public class ReferenceBook extends LibraryItem {
    private final String authorName;

    public ReferenceBook(String itemCode, String itemName, String authorName) {
        super(itemCode, itemName);
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getCategory() {
        return "REFERENCE";
    }
}
