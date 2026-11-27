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
                System.out.println("OK fine " + fine);
            } else if (command.equals("ADVANCE")) {
                libraryService.advanceDays(Integer.parseInt(fields[1]));
                System.out.println("OK today is day " + libraryService.getCurrentDay());
            
            
            
            } else if (command.equals("INVENTORY")) {
                printInventory();
            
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

}
