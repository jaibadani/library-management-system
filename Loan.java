public class Loan {
    private final Borrowable borrowedItem;
    private final Member borrower;
    private final int borrowedOnDay;
    private final int dueOnDay;

    public Loan(Borrowable borrowedItem, Member borrower, int borrowedOnDay, int dueOnDay) {
        this.borrowedItem = borrowedItem;
        this.borrower = borrower;
        this.borrowedOnDay = borrowedOnDay;
        this.dueOnDay = dueOnDay;
    }

    public Borrowable getItem() {
        return borrowedItem;
    }

    public Member getBorrower() {
        return borrower;
    }

    public int getDueDay() {
        return dueOnDay;
    }

    public int getDaysLate(int currentDay) {
        return Math.max(0, currentDay - dueOnDay);
    }

    public boolean isOverdue(int currentDay) {
        return getDaysLate(currentDay) > 0;
    }

    public int calculateFine(int currentDay) {
        return getDaysLate(currentDay) * borrowedItem.getFinePerDay();
    }
}
