import java.util.ArrayList;

abstract class K2520430_BookDecorator extends K2520430_Book {
    protected K2520430_Book decoratedBook;
    public K2520430_BookDecorator(K2520430_Book book) {
        super(book.getTitle(), book.getAuthor(), book.getCategory(), book.getIsbn(), new ArrayList<>());
        this.decoratedBook = book;
    }
    @Override
    public String getTitle() { return decoratedBook.getTitle(); }
    @Override
    public String getAuthor() { return decoratedBook.getAuthor(); }
    @Override
    public String getCategory() { return decoratedBook.getCategory(); }
    @Override
    public String getIsbn() { return decoratedBook.getIsbn(); }
}
