package items;


public class Book extends LibraryItem {
    private static final double DAILY_FEE = 0.50;

    private final String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "Book", DAILY_FEE);
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author must not be blank.");
        }
        this.author = author.trim();
    }

    public String getAuthor() { return author; }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}