
import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean isBorrowed;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }
}

class User {
    String name;
    ArrayList<Book> borrowedBooks;

    User(String name) {
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }
}

public class LibraryManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();
    static HashMap<String, User> users = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register User");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    registerUser();
                    break;
                case 4:
                    borrowBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    System.out.println("Exiting system...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    static void viewBooks() {
        System.out.println("\n--- Book List ---");
        for (Book book : books) {
            System.out.println("ID: " + book.id + ", Title: " + book.title + ", Author: " + book.author + ", Borrowed: " + book.isBorrowed);
        }
    }

    static void registerUser() {
        System.out.print("Enter User Name: ");
        String name = sc.nextLine();
        if (users.containsKey(name)) {
            System.out.println("User already exists!");
        } else {
            users.put(name, new User(name));
            System.out.println("User registered successfully!");
        }
    }

    static void borrowBook() {
        System.out.print("Enter User Name: ");
        String userName = sc.nextLine();
        User user = users.get(userName);
        if (user == null) {
            System.out.println("User not found. Register first.");
            return;
        }

        System.out.print("Enter Book ID to borrow: ");
        int bookId = sc.nextInt();
        sc.nextLine();

        for (Book book : books) {
            if (book.id == bookId) {
                if (!book.isBorrowed) {
                    book.isBorrowed = true;
                    user.borrowedBooks.add(book);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void returnBook() {
        System.out.print("Enter User Name: ");
        String userName = sc.nextLine();
        User user = users.get(userName);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ID to return: ");
        int bookId = sc.nextInt();
        sc.nextLine();

        for (Book book : user.borrowedBooks) {
            if (book.id == bookId) {
                book.isBorrowed = false;
                user.borrowedBooks.remove(book);
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found in user's borrowed list.");
    }
}
