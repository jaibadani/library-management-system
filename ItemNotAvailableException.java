public class ItemNotAvailableException extends LibraryException {
    public ItemNotAvailableException(String itemId) {
        super(itemId + " is on loan");
    }
}
