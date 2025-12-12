import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class K2520430_Book implements K2520430_ISubject {
    private String title;
    private String author;
    private String category;
    private String isbn;
    private List<String> tags;
    private K2520430_IBookState state;
    private List<K2520430_IObserver> observers = new ArrayList<>();
    private LocalDate borrowDate;
    private int timesBorrowed = 0;

    public K2520430_Book(String title, String author, String category, String isbn, List<String> tags) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.tags = tags;
        this.state = new K2520430_AvailableState();
    }

    // Setters
    public void setTitle(String t) { this.title = t; }
    public void setAuthor(String a) { this.author = a; }
    public void setCategory(String c) { this.category = c; }
    public void setBorrowDate(LocalDate d) { this.borrowDate = d; }

    // Getters
    public K2520430_IBookState getState() { return state; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getIsbn() { return isbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public void incrementBorrowCount() { this.timesBorrowed++; }
    public int getTimesBorrowed() { return timesBorrowed; }
    public void setState(K2520430_IBookState state) { this.state = state; }

    // State Actions
    public void borrow(K2520430_User user, String date) { state.borrowBook(this, user, date); }
    public void returnBook(K2520430_User user, String date) { state.returnBook(this, user, date); }
    public void reserve(K2520430_User user, String date) { state.reserveBook(this, user, date); }
    public void cancelReservation(K2520430_User user) { state.cancelReservation(this, user); }

    // Observer Actions
    public void registerObserver(K2520430_IObserver o) {
        if(!observers.contains(o)) observers.add(o);
    }
    public void removeObserver(K2520430_IObserver o) { observers.remove(o); }
    public void notifyObservers(String message) {
        for(K2520430_IObserver o : observers) o.update(message);
    }

    @Override
    public String toString() { return title; }
}
