public class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(String memberId, int limit) {
        super(memberId + " has reached the limit of " + limit);
    }
}
