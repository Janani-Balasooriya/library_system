import java.util.ArrayList;
import java.util.List;

class K2520430_BookBuilder {
    private String title;
    private String author;
    private String category;
    private String isbn;
    private List<String> tags = new ArrayList<>();

    public K2520430_BookBuilder setTitle(String title) { this.title = title; return this; }
    public K2520430_BookBuilder setAuthor(String author) { this.author = author; return this; }
    public K2520430_BookBuilder setCategory(String category) { this.category = category; return this; }
    public K2520430_BookBuilder setISBN(String isbn) { this.isbn = isbn; return this; }
    public K2520430_BookBuilder addTag(String tag) { this.tags.add(tag); return this; }

    public K2520430_Book build() {
        return new K2520430_Book(title, author, category, isbn, tags);
    }
}