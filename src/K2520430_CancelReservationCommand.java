class K2520430_CancelReservationCommand implements K2520430_ICommand {
    private K2520430_Book book;
    private K2520430_User user;
    public K2520430_CancelReservationCommand(K2520430_Book book, K2520430_User user) { this.book = book; this.user = user; }
    public void execute() { book.cancelReservation(user); }
}