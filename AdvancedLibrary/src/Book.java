public class Book {

    private final long bookId;
    private String title;
    private String author;
    private String genre;
    private boolean reserved;

    public Book(long bookId, String title, String author, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public long getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void reserve() {
        this.reserved = true;
    }

    @Override
    public String toString() {
        return "Book ID: " + this.bookId + ", Title: " + this.title + ", Author: " + this.author + ", Genre: " + this.genre + ", Reserved: " + this.reserved;

    }
}
