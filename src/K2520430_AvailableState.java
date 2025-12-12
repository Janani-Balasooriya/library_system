import java.time.LocalDate;

class K2520430_AvailableState implements K2520430_IBookState {
    public void borrowBook(K2520430_Book book, K2520430_User user, String dateStr) {
        if (user.getBorrowedCount() >= user.getBorrowingLimit()) {
            System.out.println("  [!] BLOCK: User reached limit (" + user.getBorrowingLimit() + " books).");
            return;
        }

        LocalDate borrowDate = LocalDate.parse(dateStr);
        LocalDate dueDate = borrowDate.plusDays(user.getLoanDuration());

        System.out.println("  [✔] SUCCESS: Book borrowed by " + user.getName());
        System.out.println("      Borrow Date: " + borrowDate);
        System.out.println("      Due Date:    " + dueDate + " (" + user.getType() + " gets " + user.getLoanDuration() + " days)");

        book.setState(new K2520430_BorrowedState());
        book.setBorrowDate(borrowDate);
        book.incrementBorrowCount();

        // OBSERVER: Auto-subscribe user to book to receive due date alerts
        book.registerObserver(user);

        user.recordBorrow(book);
    }
    public void returnBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [!] ERROR: Book is already in inventory.");
    }
    public void reserveBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [!] INFO: Book is available. Borrow it directly.");
    }
    public void cancelReservation(K2520430_Book book, K2520430_User user) {
        System.out.println("  [!] ERROR: No reservation exists.");
    }
    public String getStateName() { return "Available"; }
}