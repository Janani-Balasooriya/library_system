class K2520430_ReservedState implements K2520430_IBookState {
    public void borrowBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [!] BLOCK: Reserved for another user.");
    }
    public void returnBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [✔] RETURNED: Notifying person who reserved.");
        book.setState(new K2520430_AvailableState());
        book.notifyObservers("Reservation Alert: Book is now available for pickup.");
    }
    public void reserveBook(K2520430_Book book, K2520430_User user, String date) {
        System.out.println("  [!] ERROR: Already reserved.");
    }
    public void cancelReservation(K2520430_Book book, K2520430_User user) {
        System.out.println("  [✔] CANCELLED: Reservation removed.");
        book.removeObserver(user);
        book.setState(new K2520430_AvailableState());
    }
    public String getStateName() { return "Reserved"; }
}