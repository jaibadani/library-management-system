import java.util.List;
import java.util.Scanner;

public class CommandProcessor {
    private final Library libraryService = new Library();

    public void processCommand(String line) {
        if (line.trim().isEmpty()) {
            return;
        }
        try {
            String[] fields = line.split("\\|", -1);
            String command = fields[0];
            if (command.equals("ADD_BOOK")) {
                libraryService.addItem(new Book(fields[1], fields[2], fields[3]));
                System.out.println("OK");
            } else if (command.equals("ADD_MAGAZINE")) {
                libraryService.addItem(new Magazine(fields[1], fields[2], fields[3]));
                System.out.println("OK");
            } else if (command.equals("ADD_REFERENCE")) {
                libraryService.addItem(new ReferenceBook(fields[1], fields[2], fields[3]));
                System.out.println("OK");
            } else if (command.equals("ADD_MEMBER")) {
                libraryService.registerMember(createMember(fields[1], fields[2], fields[3]));
                System.out.println("OK");
            } else if (command.equals("BORROW")) {
                Loan loan = libraryService.borrow(fields[1], fields[2]);
                System.out.println("OK due on day " + loan.getDueDay());
            } else if (command.equals("RETURN")) {
                int fine = libraryService.returnItem(fields[1]);
                Loan issuedLoan = libraryService.getLoan(fields[1]);
                if (issuedLoan == null) {
                    System.out.println("OK fine " + fine);
                } else {
                    System.out.println("OK fine " + fine + ", issued to " + issuedLoan.getBorrower().getCode() + " due on day " + issuedLoan.getDueDay());
                }
            } else if (command.equals("ADVANCE")) {
                libraryService.advanceDays(Integer.parseInt(fields[1]));
                System.out.println("OK today is day " + libraryService.getCurrentDay());
            } else if (command.equals("SEARCH")) {
                printSearch(fields[1]);
            } else if (command.equals("LOANS")) {
                printLoans(fields[1]);
            } else if (command.equals("OVERDUE")) {
                printOverdue();
            } else if (command.equals("INVENTORY")) {
                printInventory();
            } else if (command.equals("RESERVE")) {
                libraryService.reserveItem(fields[1], fields[2]);
                System.out.println("OK reserved");
            }
        } catch (LibraryException exception) {
            System.out.println("ERROR " + exception.getMessage());
        }
    }

    public void runCommands(Scanner input) {
        while (input.hasNextLine()) {
            processCommand(input.nextLine());
        }
    }

    private Member createMember(String code, String name, String type) {
        if (type.equals("STUDENT")) {
            return new Student(code, name);
        }
        if (type.equals("STAFF")) {
            return new Staff(code, name);
        }
        return new Faculty(code, name);
    }

    private void printSearch(String text) {
        printItems(libraryService.searchTitles(text));
    }

    private void printLoans(String memberId) throws MemberNotFoundException {
        libraryService.getMember(memberId);
        List<Loan> loans = libraryService.getMemberLoans(memberId);
        loans.sort((first, second) -> {
            int dueComparison = Integer.compare(first.getDueDay(), second.getDueDay());
            if (dueComparison != 0) {
                return dueComparison;
            }
            return itemOf(first).getCode().compareTo(itemOf(second).getCode());
        });
        for (Loan loan : loans) {
            LibraryItem item = itemOf(loan);
            System.out.println(item.getCode() + "|" + item.getName() + "|" + loan.getDueDay());
        }
        if (loans.isEmpty()) {
            System.out.println("NONE");
        }
    }

    private void printOverdue() {
        List<Loan> loans = libraryService.findOverdueLoans();
        loans.sort((first, second) -> {
            int lateComparison = Integer.compare(second.getDaysLate(libraryService.getCurrentDay()), first.getDaysLate(libraryService.getCurrentDay()));
            if (lateComparison != 0) {
                return lateComparison;
            }
            return itemOf(first).getCode().compareTo(itemOf(second).getCode());
        });
        for (Loan loan : loans) {
            LibraryItem item = itemOf(loan);
            System.out.println(item.getCode() + "|" + loan.getBorrower().getCode() + "|" + loan.getDaysLate(libraryService.getCurrentDay()) + "|" + loan.calculateFine(libraryService.getCurrentDay()));
        }
        if (loans.isEmpty()) {
            System.out.println("NONE");
        }
    }

    private void printInventory() {
        List<LibraryItem> items = libraryService.showInventory();
        for (LibraryItem item : items) {
            String status = "NOT_BORROWABLE";
            Loan loan = libraryService.getLoan(item.getCode());
            if (item instanceof Borrowable) {
                status = loan == null ? "AVAILABLE" : "ON_LOAN|" + loan.getBorrower().getCode();
            }
            System.out.println(item.getCode() + "|" + item.getCategory() + "|" + status);
        }
        if (items.isEmpty()) {
            System.out.println("NONE");
        }
    }

    private void printItems(List<LibraryItem> items) {
        for (LibraryItem item : items) {
            System.out.println(item.getCode() + "|" + item.getCategory() + "|" + item.getName());
        }
        if (items.isEmpty()) {
            System.out.println("NONE");
        }
    }

    private LibraryItem itemOf(Loan loan) {
        return (LibraryItem) loan.getItem();
    }
}
