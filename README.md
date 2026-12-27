<div align="center">

<img src="assets/banner.png" alt="Library Management System — OOP Java Swing GUI" width="100%">

# 📚 Library Management System

**A desktop library application built with Object-Oriented Programming in Java and a Swing GUI.**

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Swing](https://img.shields.io/badge/GUI-Java%20Swing-064E3B?style=for-the-badge)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![OOP](https://img.shields.io/badge/Concepts-OOP-C9A227?style=for-the-badge)](#-oop-concepts-demonstrated)
[![No Dependencies](https://img.shields.io/badge/Dependencies-None-2E7D32?style=for-the-badge)](#-how-to-run)

</div>

---

## ✨ Features

- 📖 **Book catalogue** — view all books in a clean table with available/total copies
- 🔍 **Live search** — find books by title, author, genre, or book ID
- ➕ **Add / remove books** — with duplicate-ID and borrowed-book protection
- 👥 **Member management** — add and remove library members
- 🔄 **Issue & return books** — availability updates automatically
- 🚦 **Borrow limit** — each member can borrow up to **3 books** at a time
- 📊 **Live statistics** — total books, members, and issued books in the footer
- 🎨 **Emerald & gold interface** — tabbed layout for Books and Members

## 🧠 OOP Concepts Demonstrated

| Concept | Where it is used |
|---|---|
| **Encapsulation** | Private fields with getters/setters in `Book`, `Person`, and `Member` |
| **Inheritance** | `Member extends Person` |
| **Abstraction** | `Person` is an abstract class with an abstract `getRole()` method |
| **Polymorphism** | `Member` overrides `getRole()` and `toString()` behaviour from `Person` |
| **Collections** | `ArrayList` stores books, members, and borrowed books |
| **Separation of concerns** | Business logic lives in `Library`; the GUI only displays and collects input |
| **Event handling** | Swing buttons, search field, tabs, and dialogs |

## 🗂️ Project Structure

```text
library-management-system-java/
├── assets/
│   └── banner.png
├── src/
│   ├── Main.java         # Application entry point
│   ├── LibraryGUI.java   # Swing window, tables, buttons and dialogs
│   ├── Library.java      # Core logic: search, issue, return, add, remove
│   ├── Book.java         # Book model and copy availability
│   ├── Person.java       # Abstract base class
│   └── Member.java       # Library member and borrowed books
├── .gitignore
└── README.md
```

## ▶️ How to Run

You need **JDK 17 or newer**. No external libraries are required.

```bash
# 1. Clone the repository
git clone https://github.com/theblueeyedgem/Library-Management-System-Java.git
cd Library-Management-System-Java

# 2. Compile
javac -d out src/*.java

# 3. Run
java -cp out Main
```

> On Windows, use the same commands in Command Prompt or PowerShell from the project folder.

## 📝 Sample Data

The app starts with sample data so it can be explored immediately:

- **8 books** — including *Clean Code*, *Head First Java*, and *Introduction to Algorithms*
- **4 members** — `M001` to `M004`
- **2 books already issued** — try returning `B102` for member `M001`

Sample data is loaded in `Library.loadSampleData()` and can be edited or removed easily.

## 💡 Ideas to Extend It

- Save books and members to a file or database
- Add due dates and late-return fines
- Add a librarian login screen
- Export the catalogue to CSV

---

<div align="center">

### 👨‍💻 Author

**Uzayr Khan** — CS undergraduate at COMSATS University Islamabad, Abbottabad Campus

[![GitHub](https://img.shields.io/badge/GitHub-theblueeyedgem-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/theblueeyedgem)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Muhammad%20Uzair-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/muhammad-uzair-comsats)

⭐ If you found this project useful for learning Java OOP, consider giving it a star!

</div>
