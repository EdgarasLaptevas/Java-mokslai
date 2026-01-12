import java.util.ArrayList;
import java.util.List;

public class Member {

    final private long id;
    final private String name;
    final private int age;
    private List<Book> borrowedBooks;

    public Member(long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.borrowedBooks = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Book> getBooks() {
        return borrowedBooks;
    }

    public void setBooks(List<Book> books) {
        this.borrowedBooks = books;
    }

    public void borrowBook(Book book, int days) {
        this.borrowedBooks.add(book);
    }

    @Override
    public String toString() {

        List<String> borrowedBooksTitle = this.borrowedBooks.stream()
                .map((borrowedBook) -> borrowedBook.getTitle())
                .toList();

        return "Member " + this.id + ": " + this.name + ", Age: " + this.age + ", Books Borrowed: " + borrowedBooksTitle;

    }
}
