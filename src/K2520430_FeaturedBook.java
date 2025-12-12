class K2520430_FeaturedBook extends K2520430_BookDecorator {
    public K2520430_FeaturedBook(K2520430_Book book) { super(book); }
    @Override
    public String getTitle() { return "[⭐ FEATURED] " + super.getTitle(); }
}