public class Magazine extends LibraryItem implements Borrowable {
    private final String issueLabel;

    public Magazine(String itemCode, String itemName, String issueLabel) {
        super(itemCode, itemName);
        this.issueLabel = issueLabel;
    }

    public String getIssueLabel() {
        return issueLabel;
    }

    public String getCategory() {
        return "MAGAZINE";
    }

    public int getFinePerDay() {
        return 1;
    }
}
