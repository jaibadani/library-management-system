import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<String, LibraryItem> itemCatalog = new HashMap<>();
    private final Map<String, Member> memberRegistry = new HashMap<>();
    private final Map<String, Loan> activeLoans = new HashMap<>();
    private int currentDay = 0;

    public void addItem(LibraryItem item) {
        itemCatalog.put(item.getCode(), item);
    }

    public void registerMember(Member member) {
        memberRegistry.put(member.getCode(), member);
    }

    public Loan borrow(String memberId, String itemId) throws LibraryException {
        Member member = getMember(memberId);
        LibraryItem item = getItem(itemId);
        if (!(item instanceof Borrowable)) {
            throw new ReservationNotAllowedException(itemId + " cannot be borrowed");
        }
        if (activeLoans.containsKey(itemId)) {
            throw new ItemNotAvailableException(itemId);
        }
        int loanCount = getMemberLoans(memberId).size();
        if (!member.hasCapacity(loanCount)) {
            throw new BorrowLimitExceededException(memberId, member.getItemLimit());
        }
        Loan loan = new Loan((Borrowable) item, member, currentDay, currentDay + member.getLoanDuration());
        activeLoans.put(itemId, loan);
        return loan;
    }

    public int returnItem(String itemId) throws LibraryException {
        getItem(itemId);
        Loan loan = activeLoans.remove(itemId);
        if (loan == null) {
            throw new ItemNotOnLoanException(itemId);
        }
        int fine = loan.calculateFine(currentDay);
        return fine;
    }

    public void advanceDays(int days) {
        currentDay += days;
    }

    public List<LibraryItem> searchTitles(String text) {
        String query = text.toLowerCase();
        List<LibraryItem> items = new ArrayList<>();
        for (LibraryItem item : itemCatalog.values()) {
            if (item.getName().toLowerCase().contains(query)) {
                items.add(item);
            }
        }
        items.sort(Comparator.comparing(LibraryItem::getName).thenComparing(LibraryItem::getCode));
        return items;
    }

    public List<Loan> getMemberLoans(String memberId) {
        List<Loan> loans = new ArrayList<>();
        for (Loan loan : activeLoans.values()) {
            if (loan.getBorrower().getCode().equals(memberId)) {
                loans.add(loan);
            }
        }
        return loans;
    }

    public List<Loan> findOverdueLoans() {
        List<Loan> loans = new ArrayList<>();
        for (Loan loan : activeLoans.values()) {
            if (loan.isOverdue(currentDay)) {
                loans.add(loan);
            }
        }
        return loans;
    }

    public List<LibraryItem> showInventory() {
        List<LibraryItem> items = new ArrayList<>(itemCatalog.values());
        items.sort(Comparator.comparing(LibraryItem::getCode));
        return items;
    }

    public int getCurrentDay() {
        return currentDay;
    }

    public LibraryItem getItem(String itemId) throws ItemNotFoundException {
        LibraryItem item = itemCatalog.get(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }
        return item;
    }

    public Member getMember(String memberId) throws MemberNotFoundException {
        Member member = memberRegistry.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        return member;
    }

    public Loan getLoan(String itemId) {
        return activeLoans.get(itemId);
    }

}
