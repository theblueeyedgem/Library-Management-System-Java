import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class LibraryGUI extends JFrame {
    private static final Color EMERALD = new Color(6, 78, 59);
    private static final Color EMERALD_LIGHT = new Color(16, 120, 90);
    private static final Color GOLD = new Color(201, 162, 39);
    private static final Color BACKGROUND = new Color(245, 247, 245);

    private final Library library;
    private final DefaultTableModel bookModel;
    private final DefaultTableModel memberModel;
    private final JTable bookTable;
    private final JTable memberTable;
    private final JTextField searchField;
    private final JLabel statusLabel;
    private final JLabel statsLabel;

    public LibraryGUI(Library library) {
        this.library = library;

        setTitle("Library Management System");
        setSize(980, 640);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(10, 10));

        add(createHeader(), BorderLayout.NORTH);

        bookModel = new DefaultTableModel(
                new String[]{"Book ID", "Title", "Author", "Genre", "Available", "Total"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        memberModel = new DefaultTableModel(
                new String[]{"Member ID", "Name", "Email", "Borrowed Books", "Count"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = createTable(bookModel);
        memberTable = createTable(memberModel);
        searchField = new JTextField(24);
        statusLabel = new JLabel("Ready.");
        statsLabel = new JLabel();

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Books", createBooksPanel());
        tabs.addTab("Members", createMembersPanel());
        add(tabs, BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        refreshBooks("");
        refreshMembers();
        refreshStats();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EMERALD);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel title = new JLabel("Library Management System");
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("OOP Java  •  Swing GUI  •  Books, members, issue & return");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(220, 235, 225));

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 4));
        text.setOpaque(false);
        text.add(title);
        text.add(subtitle);
        header.add(text, BorderLayout.WEST);
        return header;
    }

    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchPanel.setBackground(BACKGROUND);
        searchPanel.add(new JLabel("Search title, author, genre or ID:"));
        searchPanel.add(searchField);

        JButton searchButton = createButton("Search");
        searchButton.addActionListener(e -> {
            refreshBooks(searchField.getText());
            setStatus("Showing results for \"" + searchField.getText().trim() + "\".");
        });
        searchField.addActionListener(e -> searchButton.doClick());

        JButton clearButton = createButton("Show All");
        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshBooks("");
            setStatus("Showing all books.");
        });

        searchPanel.add(searchButton);
        searchPanel.add(clearButton);
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);
        panel.add(createBookButtons(), BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createBookButtons() {
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        buttons.setBackground(BACKGROUND);

        JButton addButton = createButton("Add Book");
        addButton.addActionListener(e -> addBook());

        JButton removeButton = createButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelectedBook());

        JButton issueButton = createButton("Issue Book");
        issueButton.addActionListener(e -> issueBook());

        JButton returnButton = createButton("Return Book");
        returnButton.addActionListener(e -> returnBook());

        buttons.add(addButton);
        buttons.add(removeButton);
        buttons.add(issueButton);
        buttons.add(returnButton);
        return buttons;
    }

    private JPanel createMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JScrollPane(memberTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        buttons.setBackground(BACKGROUND);

        JButton addButton = createButton("Add Member");
        addButton.addActionListener(e -> addMember());

        JButton removeButton = createButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelectedMember());

        buttons.add(addButton);
        buttons.add(removeButton);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(2, 0, 0, 0, GOLD),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)));

        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        statsLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        statsLabel.setForeground(EMERALD);
        statsLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(statsLabel, BorderLayout.EAST);
        return footer;
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(EMERALD);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(209, 240, 224));
        table.setGridColor(new Color(220, 226, 220));
        return table;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(EMERALD_LIGHT);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 1),
                BorderFactory.createEmptyBorder(7, 14, 7, 14)));
        return button;
    }

    private void refreshBooks(String keyword) {
        bookModel.setRowCount(0);
        for (Book book : library.searchBooks(keyword)) {
            bookModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getGenre(),
                    book.getAvailableCopies(),
                    book.getTotalCopies()
            });
        }
    }

    private void refreshMembers() {
        memberModel.setRowCount(0);
        for (Member member : library.getMembers()) {
            StringBuilder borrowed = new StringBuilder();
            for (Book book : member.getBorrowedBooks()) {
                if (borrowed.length() > 0) {
                    borrowed.append(", ");
                }
                borrowed.append(book.getTitle());
            }
            memberModel.addRow(new Object[]{
                    member.getId(),
                    member.getName(),
                    member.getEmail(),
                    borrowed.length() == 0 ? "—" : borrowed.toString(),
                    member.getBorrowedCount() + " / " + Member.MAX_BORROW_LIMIT
            });
        }
    }

    private void refreshAll() {
        refreshBooks(searchField.getText());
        refreshMembers();
        refreshStats();
    }

    private void refreshStats() {
        statsLabel.setText("Books: " + library.getTotalBooks()
                + "   Members: " + library.getTotalMembers()
                + "   Issued: " + library.getIssuedCount());
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private String selectedBookId() {
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return String.valueOf(bookModel.getValueAt(row, 0));
    }

    private void addBook() {
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField genreField = new JTextField();
        JTextField copiesField = new JTextField("1");

        Object[] fields = {
                "Book ID:", idField,
                "Title:", titleField,
                "Author:", authorField,
                "Genre:", genreField,
                "Total copies:", copiesField
        };

        int choice = JOptionPane.showConfirmDialog(
                this, fields, "Add Book", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String genre = genreField.getText().trim();
            int copies = Integer.parseInt(copiesField.getText().trim());

            if (id.isEmpty() || title.isEmpty() || author.isEmpty() || copies <= 0) {
                showMessage("Please fill ID, title and author, and enter copies greater than 0.");
                return;
            }

            Book book = new Book(id, title, author, genre.isEmpty() ? "General" : genre, copies);
            if (library.addBook(book)) {
                refreshAll();
                setStatus("Added book \"" + title + "\".");
            } else {
                showMessage("A book with ID " + id + " already exists.");
            }
        } catch (NumberFormatException ex) {
            showMessage("Total copies must be a whole number.");
        }
    }

    private void removeSelectedBook() {
        String bookId = selectedBookId();
        if (bookId == null) {
            showMessage("Select a book first.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
                this, "Remove book " + bookId + "?", "Confirm Remove",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        if (library.removeBook(bookId)) {
            refreshAll();
            setStatus("Removed book " + bookId + ".");
        } else {
            showMessage("This book cannot be removed while a member has borrowed it.");
        }
    }

    private void issueBook() {
        String bookId = selectedBookId();
        if (bookId == null) {
            showMessage("Select a book to issue first.");
            return;
        }
        String memberId = JOptionPane.showInputDialog(
                this, "Enter member ID (for example M001):", "Issue Book", JOptionPane.PLAIN_MESSAGE);
        if (memberId == null || memberId.trim().isEmpty()) {
            return;
        }
        String result = library.issueBook(memberId.trim(), bookId);
        refreshAll();
        setStatus(result);
        showMessage(result);
    }

    private void returnBook() {
        String bookId = selectedBookId();
        if (bookId == null) {
            showMessage("Select the book being returned first.");
            return;
        }
        String memberId = JOptionPane.showInputDialog(
                this, "Enter member ID (for example M001):", "Return Book", JOptionPane.PLAIN_MESSAGE);
        if (memberId == null || memberId.trim().isEmpty()) {
            return;
        }
        String result = library.returnBook(memberId.trim(), bookId);
        refreshAll();
        setStatus(result);
        showMessage(result);
    }

    private void addMember() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();

        Object[] fields = {
                "Member ID:", idField,
                "Name:", nameField,
                "Email:", emailField
        };

        int choice = JOptionPane.showConfirmDialog(
                this, fields, "Add Member", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            showMessage("Please fill member ID, name and email.");
            return;
        }

        if (library.addMember(new Member(id, name, email))) {
            refreshAll();
            setStatus("Added member " + name + ".");
        } else {
            showMessage("A member with ID " + id + " already exists.");
        }
    }

    private void removeSelectedMember() {
        int row = memberTable.getSelectedRow();
        if (row < 0) {
            showMessage("Select a member first.");
            return;
        }
        String memberId = String.valueOf(memberModel.getValueAt(row, 0));
        int choice = JOptionPane.showConfirmDialog(
                this, "Remove member " + memberId + "?", "Confirm Remove",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        if (library.removeMember(memberId)) {
            refreshAll();
            setStatus("Removed member " + memberId + ".");
        } else {
            showMessage("This member cannot be removed until all borrowed books are returned.");
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Library Management System",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
