interface K2520430_IBookState {
    void borrowBook(K2520430_Book book, K2520430_User user, String date);
    void returnBook(K2520430_Book book, K2520430_User user, String date);
    void reserveBook(K2520430_Book book, K2520430_User user, String date);
    void cancelReservation(K2520430_Book book, K2520430_User user);
    String getStateName();
}