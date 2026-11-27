public abstract class LibraryItem {
    private final String itemCode;
    private final String itemName;

    public LibraryItem(String itemCode, String itemName) {
        this.itemCode = itemCode;
        this.itemName = itemName;
    }

    public String getCode() {
        return itemCode;
    }

    public String getName() {
        return itemName;
    }

    public abstract String getCategory();
}
