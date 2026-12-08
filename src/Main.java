import items.Book;
import items.DVD;
import items.LibraryItem;
import items.Magazine;
import people.Member;
import people.Student;
import people.Teacher;

import java.util.Locale;
import java.util.Scanner;


public class Main {
    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String line = readLine();
            if (line == null) {
                break;
            }
            switch (line.trim()) {
                case "1": addItem(); break;
                case "2": registerMember(); break;
                case "3": library.displayItems(); break;
                case "4": library.displayMembers(); break;
                case "5": borrowItem(); break;
                case "6": returnItem(); break;
                case "0": running = false; break;
                default:  System.out.println("Unknown option. Please choose 0 to 6.");
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    // ---------- Menu option methods ----------

    private static void addItem() {
        System.out.println("Item type: 1) Book  2) Magazine  3) DVD");
        Integer type = readInt("Choose type: ");
        if (type == null) return;
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        Integer id = readPositiveInt("Catalogue ID: ");
        if (id == null) return;
        String title = readNonBlank("Title: ");
        if (title == null) return;

        LibraryItem item;
        try {
            if (type == 1) {
                String author = readNonBlank("Author: ");
                if (author == null) return;
                item = new Book(id, title, author);
            } else if (type == 2) {
                Integer issue = readPositiveInt("Issue number: ");
                if (issue == null) return;
                item = new Magazine(id, title, issue);
            } else {
                Integer minutes = readPositiveInt("Duration in minutes: ");
                if (minutes == null) return;
                item = new DVD(id, title, minutes);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid details: " + e.getMessage());
            return;
        }

        if (library.addItem(item)) {
            System.out.println("Item added: " + item.getSummary());
        }
    }

    private static void registerMember() {
        System.out.println("Member type: 1) Student  2) Teacher");
        Integer type = readInt("Choose type: ");
        if (type == null) return;
        if (type < 1 || type > 2) {
            System.out.println("Invalid member type.");
            return;
        }

        Integer id = readPositiveInt("Membership ID: ");
        if (id == null) return;
        String name = readNonBlank("Name: ");
        if (name == null) return;

        Member member;
        try {
            if (type == 1) {
                Integer grade = readInt("Grade (1-12): ");
                if (grade == null) return;
                if (grade < 1 || grade > 12) {
                    System.out.println("Grade must be between 1 and 12.");
                    return;
                }
                member = new Student(id, name, grade);
            } else {
                String department = readNonBlank("Department: ");
                if (department == null) return;
                member = new Teacher(id, name, department);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid details: " + e.getMessage());
            return;
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered: " + member.getSummary());
        }
    }

    private static void borrowItem() {
        Integer memberId = readInt("Member ID: ");
        if (memberId == null) return;
        Integer itemId = readInt("Item ID: ");
        if (itemId == null) return;

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item " + itemId + " borrowed by member " + memberId + ".");
        }
    }

    private static void returnItem() {
        Integer memberId = readInt("Member ID: ");
        if (memberId == null) return;
        Integer itemId = readInt("Item ID: ");
        if (itemId == null) return;
        Integer daysLate = readInt("Days late (0 if on time): ");
        if (daysLate == null) return;

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.println("Item returned. " + String.format(Locale.US, "Late fee: EGP %.2f", fee));
        }
    }

    // ---------- Input helpers ----------

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Bayt Al Hekma Library ===");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
        System.out.print("\nChoose an option: ");
    }

    // Reads a line, or returns null if the input has ended
    private static String readLine() {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    // Reads the whole number. Returns null (after a message) if it is not valid
    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        String line = readLine();
        if (line == null) {
            System.out.println("No input received.");
            return null;
        }
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter a whole number.");
            return null;
        }
    }

    private static Integer readPositiveInt(String prompt) {
        Integer value = readInt(prompt);
        if (value != null && value <= 0) {
            System.out.println("The number must be greater than 0.");
            return null;
        }
        return value;
    }

    // Reads required inputs. Returns null (after a message) if blank
    private static String readNonBlank(String prompt) {
        System.out.print(prompt);
        String line = readLine();
        if (line == null || line.trim().isEmpty()) {
            System.out.println("This field cannot be blank.");
            return null;
        }
        return line.trim();
    }
}