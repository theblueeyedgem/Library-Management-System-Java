import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public boolean addBook(Book book) {
        if (findBookById(book.getId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    public boolean removeBook(String bookId) {
        Book book = findBookById(bookId);
        if (book == null) {
            return false;
        }
        for (Member member : members) {
            if (member.hasBorrowed(book)) {
                return false;
            }
        }
        books.remove(book);
        return true;
    }

    public boolean addMember(Member member) {
        if (findMemberById(member.getId()) != null) {
            return false;
        }
        members.add(member);
        return true;
    }

    public boolean removeMember(String memberId) {
        Member member = findMemberById(memberId);
        if (member == null || member.getBorrowedCount() > 0) {
            return false;
        }
        members.remove(member);
        return true;
    }

    public Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(bookId)) {
                return book;
            }
        }
        return null;
    }

    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    public List<Book> searchBooks(String keyword) {
        List<Book> results = new ArrayList<>();
        String query = keyword.trim().toLowerCase();
        for (Book book : books) {
            if (query.isEmpty()
                    || book.getId().toLowerCase().contains(query)
                    || book.getTitle().toLowerCase().contains(query)
                    || book.getAuthor().toLowerCase().contains(query)
                    || book.getGenre().toLowerCase().contains(query)) {
                results.add(book);
            }
        }
        return results;
    }

    public String issueBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        if (member == null) {
            return "Member not found: " + memberId;
        }
        Book book = findBookById(bookId);
        if (book == null) {
            return "Book not found: " + bookId;
        }
        if (!member.canBorrow()) {
            return member.getName() + " has reached the borrow limit of "
                    + Member.MAX_BORROW_LIMIT + " books.";
        }
        if (!book.isAvailable()) {
            return "No copies available for \"" + book.getTitle() + "\".";
        }
        book.issue();
        member.borrow(book);
        return "Issued \"" + book.getTitle() + "\" to " + member.getName() + ".";
    }

    public String returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        if (member == null) {
            return "Member not found: " + memberId;
        }
        Book book = findBookById(bookId);
        if (book == null) {
            return "Book not found: " + bookId;
        }
        if (!member.returnBook(book)) {
            return member.getName() + " has not borrowed \"" + book.getTitle() + "\".";
        }
        book.returnBook();
        return "Returned \"" + book.getTitle() + "\" from " + member.getName() + ".";
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public int getTotalBooks() {
        return books.size();
    }

    public int getTotalMembers() {
        return members.size();
    }

    public int getIssuedCount() {
        int count = 0;
        for (Member member : members) {
            count += member.getBorrowedCount();
        }
        return count;
    }

    public void loadSampleData() {
        addBook(new Book("B101", "Clean Code", "Robert C. Martin", "Programming", 3));
        addBook(new Book("B102", "Head First Java", "Kathy Sierra", "Programming", 4));
        addBook(new Book("B103", "Introduction to Algorithms", "Thomas H. Cormen", "Computer Science", 2));
        addBook(new Book("B104", "The Pragmatic Programmer", "Andrew Hunt", "Programming", 2));
        addBook(new Book("B105", "Database System Concepts", "Abraham Silberschatz", "Databases", 3));
        addBook(new Book("B106", "Operating System Concepts", "Abraham Silberschatz", "Operating Systems", 2));
        addBook(new Book("B107", "Atomic Habits", "James Clear", "Self Development", 5));
        addBook(new Book("B108", "The Alchemist", "Paulo Coelho", "Fiction", 4));

        addMember(new Member("M001", "Muhammad Uzair", "uzair@example.com"));
        addMember(new Member("M002", "Saad Ali", "saad@example.com"));
        addMember(new Member("M003", "Sameer Saeed", "sameer@example.com"));
        addMember(new Member("M004", "Ayesha Khan", "ayesha@example.com"));

        issueBook("M001", "B102");
        issueBook("M002", "B101");
    }
}
