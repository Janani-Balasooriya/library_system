import java.util.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

public class K2520430_LibrarySystem {

    static List<K2520430_Book> inventory = new ArrayList<>();
    static List<K2520430_User> users = new ArrayList<>();
    static K2520430_Invoker invoker = new K2520430_Invoker();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        preloadData();

        while (true) {
            printHeader("LIBRARIAN WORKSTATION - MAIN MENU");
            System.out.println("  1. Circulation Desk (Borrow/Return)");
            System.out.println("  2. Book Inventory Management");
            System.out.println("  3. User Directory Management");
            System.out.println("  4. Reports Dashboard");
            System.out.println("  5. Shutdown System");
            System.out.println("---------------------------------------------------------------");
            System.out.print("  >> Select Task: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1": circulationDesk(); break;
                case "2": manageBooks(); break;
                case "3": manageUsers(); break;
                case "4": viewReports(); break;
                case "5":
                    System.out.println("  System shutting down...");
                    return;
                default:
                    System.out.println("  [!] Invalid selection.");
                    pause();
            }
        }
    }

    // SAFE DATE INPUT HELPER (PREVENTS CRASHES)
    private static String getDateInput(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            String input = scanner.nextLine().trim();
            try {
                // Try parsing it. If it works, return it.
                LocalDate.parse(input);
                return input;
            } catch (DateTimeParseException e) {
                System.out.println("  [!] Invalid Date Format. Please use YYYY-MM-DD (e.g., 2025-01-01).");
            }
        }
    }

    //   MODULE 1: CIRCULATION DESK
    private static void circulationDesk() {
        printHeader("CIRCULATION DESK");
        K2520430_User user = selectUser();
        if (user == null) return;

        while (true) {
            printHeader("SERVING USER: " + user.getName().toUpperCase());
            System.out.println("  ID: " + user.getId() + " | Type: " + user.getType());
            System.out.println("  Status: " + user.getBorrowedCount() + "/" + user.getBorrowingLimit() + " books borrowed.");
            System.out.println("---------------------------------------------------------------");
            System.out.println("  1. Borrow Book");
            System.out.println("  2. Accept Return");
            System.out.println("  3. Place Reservation");
            System.out.println("  4. Cancel Reservation");
            System.out.println("  5. Check Notifications (Due Dates/Overdue)");
            System.out.println("  6. Finish Serving User");
            System.out.print("  >> Action: ");

            String action = scanner.nextLine();
            if (action.equals("6")) break;

            switch (action) {
                case "1":
                    K2520430_Book b1 = selectBook();
                    if(b1 != null) {
                        // USES SAFE DATE INPUT
                        String date = getDateInput("Enter Borrow Date (YYYY-MM-DD): ");
                        invoker.executeCommand(new K2520430_BorrowCommand(b1, user, date));
                        pause();
                    }
                    break;
                case "2":
                    K2520430_Book b2 = selectBook();
                    if(b2 != null) {
                        // USES SAFE DATE INPUT
                        String date = getDateInput("Enter Return Date (YYYY-MM-DD): ");
                        invoker.executeCommand(new K2520430_ReturnCommand(b2, user, date));
                        pause();
                    }
                    break;
                case "3":
                    K2520430_Book b3 = selectBook();
                    if(b3 != null) {
                        // USES SAFE DATE INPUT
                        String date = getDateInput("Enter Reservation Date (YYYY-MM-DD): ");
                        invoker.executeCommand(new K2520430_ReserveCommand(b3, user, date));
                        pause();
                    }
                    break;
                case "4":
                    K2520430_Book b4 = selectBook();
                    if(b4 != null) { invoker.executeCommand(new K2520430_CancelReservationCommand(b4, user)); pause(); }
                    break;
                case "5":
                    checkNotifications(user);
                    pause();
                    break;
            }
        }
    }

    private static void checkNotifications(K2520430_User user) {
        LocalDate current = LocalDate.now(); // SYSTEM DATE
        System.out.println("\n  [SYSTEM] CHECKING NOTIFICATIONS (Date: " + current + ")...");

        List<K2520430_Book> borrowedList = user.getBorrowedBooks();

        if(borrowedList.isEmpty()) {
            System.out.println("  [INFO] No active borrowed books to check.");
        } else {
            for(K2520430_Book b : borrowedList) {
                LocalDate due = b.getBorrowDate().plusDays(user.getLoanDuration());
                long daysUntilDue = ChronoUnit.DAYS.between(current, due);

                if(daysUntilDue < 0) {
                    b.notifyObservers("URGENT: '" + b.getTitle() + "' was due on " + due + ". Please return immediately.");
                } else if (daysUntilDue <= 3) {
                    b.notifyObservers("REMINDER: '" + b.getTitle() + "' is due in " + daysUntilDue + " days (" + due + ").");
                } else {
                    System.out.println("  [OK] '" + b.getTitle() + "' is not due yet (Due: " + due + ")");
                }
            }
        }
    }

    //   MODULE 2: BOOK MANAGEMENT
    private static void manageBooks() {
        while(true) {
            printHeader("INVENTORY MANAGEMENT");
            printBookTable();
            System.out.println("  1. Add New Book");
            System.out.println("  2. Update Book");
            System.out.println("  3. Remove Book");
            System.out.println("  4. Back");
            System.out.print("  >> Action: ");
            String op = scanner.nextLine();

            if(op.equals("4")) break;

            if(op.equals("1")) {
                System.out.print("  Enter Title: "); String t = scanner.nextLine();
                System.out.print("  Enter Author: "); String a = scanner.nextLine();
                System.out.print("  Enter Category: "); String c = scanner.nextLine();
                System.out.print("  Enter ISBN: "); String i = scanner.nextLine();
                K2520430_Book newBook = new K2520430_BookBuilder()
                        .setTitle(t).setAuthor(a).setCategory(c).setISBN(i).build();
                inventory.add(newBook);
                System.out.println("  [✔] Book Added to Inventory.");
                pause();
            } else if(op.equals("2")) {
                K2520430_Book b = selectBook();
                if(b != null) {
                    System.out.print("  Enter New Title ("+b.getTitle()+"): "); String t = scanner.nextLine();
                    if(!t.isEmpty()) b.setTitle(t);
                    System.out.print("  Enter New Author ("+b.getAuthor()+"): "); String a = scanner.nextLine();
                    if(!a.isEmpty()) b.setAuthor(a);
                    System.out.print("  Enter New Category ("+b.getCategory()+"): "); String c = scanner.nextLine();
                    if(!c.isEmpty()) b.setCategory(c);
                    System.out.println("  [✔] Book Details Updated.");
                    pause();
                }
            } else if(op.equals("3")) {
                K2520430_Book b = selectBook();
                if(b != null) { inventory.remove(b); System.out.println("  [✔] Book Removed."); pause(); }
            }
        }
    }

    //   MODULE 3: USER MANAGEMENT
    private static void manageUsers() {
        while(true) {
            printHeader("USER DIRECTORY");
            printUserTable();
            System.out.println("  1. Register New User");
            System.out.println("  2. Back");
            System.out.print("  >> Action: ");
            if(scanner.nextLine().equals("2")) break;

            System.out.print("  Enter Name: "); String name = scanner.nextLine();
            System.out.print("  Enter Email: "); String email = scanner.nextLine();
            System.out.print("  Enter Contact No: "); String contact = scanner.nextLine();
            System.out.print("  Enter Type (Student/Faculty/Guest): "); String type = scanner.nextLine();

            String newId = "U" + (users.size() + 1001);
            users.add(new K2520430_User(newId, name, email, contact, type));
            System.out.println("  [✔] User Registered with ID: " + newId);
            pause();
        }
    }

    //   MODULE 4: REPORTS
    private static void viewReports() {
        while (true) {
            printHeader("LIBRARIAN REPORTS DASHBOARD");
            System.out.println("  1. Report: Most Popular Books");
            System.out.println("  2. Report: Active Borrowers");
            System.out.println("  3. Report: Overdue Books");
            System.out.println("  4. Back to Main Menu");
            System.out.print("  >> Select Report: ");
            String choice = scanner.nextLine();
            System.out.println();

            if (choice.equals("4")) break;

            if (choice.equals("1")) {
                System.out.println("  [REPORT: MOST POPULAR]");
                inventory.stream().sorted((b1, b2) -> b2.getTimesBorrowed() - b1.getTimesBorrowed())
                        .forEach(b -> System.out.println("  - " + b.getTitle() + " (Borrowed " + b.getTimesBorrowed() + " times)"));
                pause();
            } else if (choice.equals("2")) {
                // ACTIVE BORROWERS TABLE
                System.out.println("  [REPORT: ACTIVE BORROWERS]");
                String fmt = "  | %-6s | %-18s | %-25s | %-12s | %-12s |%n";
                System.out.println("  +--------+--------------------+---------------------------+--------------+--------------+");
                System.out.printf(fmt, "UserID", "Name", "Book Title", "Borrow Date", "Due Date");
                System.out.println("  +--------+--------------------+---------------------------+--------------+--------------+");

                boolean found = false;
                for(K2520430_User u : users) {
                    for(K2520430_Book b : u.getBorrowedBooks()) {
                        LocalDate due = b.getBorrowDate().plusDays(u.getLoanDuration());
                        String title = b.getTitle().length() > 22 ? b.getTitle().substring(0, 22)+"..." : b.getTitle();
                        System.out.printf(fmt, u.getId(), u.getName(), title, b.getBorrowDate(), due);
                        found = true;
                    }
                }
                if(!found) System.out.println("  | No active borrowers found.                                                            |");
                System.out.println("  +--------+--------------------+---------------------------+--------------+--------------+");
                pause();

            } else if (choice.equals("3")) {
                // OVERDUE BOOKS TABLE
                System.out.println("  [REPORT: OVERDUE BOOKS]");
                String fmt = "  | %-4s | %-20s | %-12s | %-12s | %-15s | %-10s |%n";
                System.out.println("  +------+----------------------+--------------+--------------+-----------------+------------+");
                System.out.printf(fmt, "ID", "Book Title", "Borrowed", "Due Date", "Borrower", "Est. Fine");
                System.out.println("  +------+----------------------+--------------+--------------+-----------------+------------+");

                LocalDate today = LocalDate.now();
                boolean found = false;

                // To show Book ID properly, we find the book in the inventory first
                for(K2520430_User u : users) {
                    for(K2520430_Book b : u.getBorrowedBooks()) {
                        LocalDate due = b.getBorrowDate().plusDays(u.getLoanDuration());
                        long daysLate = ChronoUnit.DAYS.between(due, today);

                        if(daysLate > 0) {
                            int bookId = inventory.indexOf(b) + 1; // Get ID from main inventory list
                            double fine = u.calculateFine(daysLate);
                            String title = b.getTitle().length() > 17 ? b.getTitle().substring(0, 17)+"..." : b.getTitle();
                            String uName = u.getName().length() > 13 ? u.getName().substring(0, 13)+".." : u.getName();

                            System.out.printf(fmt, bookId, title, b.getBorrowDate(), due, uName, "LKR " + fine);
                            found = true;
                        }
                    }
                }
                if(!found) System.out.println("  | No overdue books found (as of " + today + ").                                        |");
                System.out.println("  +------+----------------------+--------------+--------------+-----------------+------------+");
                pause();
            }
        }
    }

    //   UI HELPERS
    private static void printHeader(String title) {
        System.out.println("\n\n===============================================================");
        System.out.println("  " + title);
        System.out.println("===============================================================");
    }

    private static void pause() {
        System.out.println("\n  >> Press Enter to continue...");
        scanner.nextLine();
    }

    private static void printBookTable() {
        String fmt = "  | %-4s | %-40s | %-20s | %-15s | %-15s | %-12s |%n";
        System.out.println("  +------+------------------------------------------+----------------------+-----------------+-----------------+--------------+");
        System.out.printf(fmt, "ID", "Title", "Author", "Category", "ISBN", "Status");
        System.out.println("  +------+------------------------------------------+----------------------+-----------------+-----------------+--------------+");

        for (int i = 0; i < inventory.size(); i++) {
            K2520430_Book b = inventory.get(i);
            String t = b.getTitle().length() > 37 ? b.getTitle().substring(0, 37) + "..." : b.getTitle();
            String a = b.getAuthor().length() > 18 ? b.getAuthor().substring(0, 18) + "." : b.getAuthor();
            System.out.printf(fmt, (i + 1), t, a, b.getCategory(), b.getIsbn(), b.getState().getStateName());
        }
        System.out.println("  +------+------------------------------------------+----------------------+-----------------+-----------------+--------------+");
    }

    private static void printUserTable() {
        String fmt = "  | %-6s | %-20s | %-25s | %-12s | %-10s |%n";
        System.out.println("  +--------+----------------------+---------------------------+--------------+------------+");
        System.out.printf(fmt, "ID", "Name", "Email", "Contact", "Type");
        System.out.println("  +--------+----------------------+---------------------------+--------------+------------+");
        for (K2520430_User u : users) {
            System.out.printf(fmt, u.getId(), u.getName(), u.getEmail(), u.getContact(), u.getType());
        }
        System.out.println("  +--------+----------------------+---------------------------+--------------+------------+");
    }

    private static K2520430_Book selectBook() {
        printBookTable();
        System.out.print("\n  >> Enter Inventory ID to select (0 to cancel): ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (id > 0 && id <= inventory.size()) return inventory.get(id - 1);
        } catch (Exception e) {}
        return null;
    }

    private static K2520430_User selectUser() {
        printUserTable();
        System.out.print("\n  >> Enter User ID (e.g., U1001): ");
        String id = scanner.nextLine();
        for(K2520430_User u : users) {
            if(u.getId().equalsIgnoreCase(id)) return u;
        }
        System.out.println("  [!] User Not Found.");
        pause();
        return null;
    }

    private static void preloadData() {
        K2520430_Book b1 = new K2520430_BookBuilder()
                .setTitle("Design Patterns").setAuthor("Erich Gamma").setCategory("CS").setISBN("978-1001").build();
        K2520430_Book b2 = new K2520430_BookBuilder()
                .setTitle("Clean Code").setAuthor("Robert Martin").setCategory("CS").setISBN("978-1002").build();
        K2520430_Book b3 = new K2520430_BookBuilder()
                .setTitle("The Village by the Sea").setAuthor("Anita Desai").setCategory("SE").setISBN("978-1003").build();

        inventory.add(new K2520430_FeaturedBook(b1));
        inventory.add(b2);
        inventory.add(b3);

        users.add(new K2520430_User("U1001", "Janani Balasooriya", "janani@gmail.com", "0771234567", "Student"));
        users.add(new K2520430_User("U1002", "Dr. Thilak", "thilak@gmail.com", "0779876543", "Faculty"));
    }
}