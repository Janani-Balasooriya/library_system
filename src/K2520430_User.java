import java.util.ArrayList;
import java.util.List;

class K2520430_User implements K2520430_IObserver {
    private String id;
    private String name;
    private String email;
    private String contactNumber;
    private K2520430_IFineStrategy fineStrategy;
    private List<K2520430_Book> borrowedBooks = new ArrayList<>();

    public K2520430_User(String id, String name, String email, String contactNumber, String memberType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        setStrategy(memberType);
    }

    private void setStrategy(String type) {
        switch(type) {
            case "Student": this.fineStrategy = new K2520430_StudentFine(); break;
            case "Faculty": this.fineStrategy = new K2520430_FacultyFine(); break;
            default: this.fineStrategy = new K2520430_GuestFine(); break;
        }
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getContact() { return contactNumber; }
    public String getType() { return fineStrategy.getType(); }

    public int getBorrowingLimit() { return fineStrategy.getBorrowingLimit(); }
    public int getLoanDuration() { return fineStrategy.getLoanDurationDays(); }
    public int getBorrowedCount() { return borrowedBooks.size(); }
    public List<K2520430_Book> getBorrowedBooks() { return borrowedBooks; }

    public void recordBorrow(K2520430_Book book) { borrowedBooks.add(book); }
    public void recordReturn(K2520430_Book book) { borrowedBooks.remove(book); }

    public double calculateFine(long daysLate) {
        return fineStrategy.calculateFine(daysLate);
    }

    @Override
    public void update(String message) {
        System.out.println("  [📧 ALERT TO " + email + "]: " + message);
    }
}
