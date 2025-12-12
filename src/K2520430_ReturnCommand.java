class K2520430_ReturnCommand implements K2520430_ICommand {
    private K2520430_Book book;
    private K2520430_User user;
    private String date;
    public K2520430_ReturnCommand(K2520430_Book book, K2520430_User user, String date) {
        this.book = book; this.user = user; this.date = date;
    }
    public void execute() { book.returnBook(user, date); }
}