import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member extends Person {
    public static final int MAX_BORROW_LIMIT = 3;

    private final List<Book> borrowedBooks = new ArrayList<>();

    public Member(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Member";
    }

    public boolean canBorrow() {
        return borrowedBooks.size() < MAX_BORROW_LIMIT;
    }

    public void borrow(Book book) {
        borrowedBooks.add(book);
    }

    public boolean returnBook(Book book) {
        return borrowedBooks.remove(book);
    }

    public boolean hasBorrowed(Book book) {
        return borrowedBooks.contains(book);
    }

    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public int getBorrowedCount() {
        return borrowedBooks.size();
    }
}
