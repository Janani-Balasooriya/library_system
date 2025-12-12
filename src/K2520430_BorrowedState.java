import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class K2520430_BorrowedState implements K2520430_IBookState {
    public void borrowBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [!] ERROR: Book is currently borrowed.");
    }
    public void returnBook(K2520430_Book book, K2520430_User user, String returnDateStr) {
        LocalDate returnDate = LocalDate.parse(returnDateStr);
        LocalDate borrowDate = book.getBorrowDate();
        LocalDate dueDate = borrowDate.plusDays(user.getLoanDuration());

        System.out.println("  [✔] RETURN PROCESSED for " + user.getName());
        System.out.println("      Due Date:    " + dueDate);
        System.out.println("      Return Date: " + returnDate);

        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        if (daysLate > 0) {
            double fine = user.calculateFine(daysLate);
            System.out.println("      [!] OVERDUE: " + daysLate + " days late.");
            System.out.println("      [!] FINE APPLIED: LKR " + fine + " (Rate: " + (fine/daysLate) + "/day)");
        } else {
            System.out.println("      [✔] ON TIME: No fine.");
        }

        book.setState(new K2520430_AvailableState());
        book.setBorrowDate(null);

        // OBSERVER: Unsubscribe user as they returned the book
        book.removeObserver(user);

        user.recordReturn(book);
        book.notifyObservers("Book '" + book.getTitle() + "' is back in stock.");
    }
    public void reserveBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [✔] RESERVED: Placed hold for " + user.getName() + " on " + date);
        book.registerObserver(user);
        book.setState(new K2520430_ReservedState());
    }
    public void cancelReservation(K2520430_Book book, K2520430_User user) {
        System.out.println("  [!] ERROR: Cannot cancel active loan.");
    }
    public String getStateName() { return "Borrowed"; }
}
