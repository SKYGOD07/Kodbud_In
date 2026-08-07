import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
    
    @Override
    public String toString() {
        return "'" + title + "' by " + author;
    }
}

public class LibraryManager {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add new book");
            System.out.println("2. Display all books");
            System.out.println("3. Search book by title");
            System.out.println("4. Remove a book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    books.add(new Book(title, author));
                    System.out.println("Book added successfully.");
                    break;
                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available in the library.");
                    } else {
                        System.out.println("Library Books:");
                        for (int i = 0; i < books.size(); i++) {
                            System.out.println((i + 1) + ". " + books.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter title to search: ");
                    String search = scanner.nextLine();
                    boolean found = false;
                    for (Book b : books) {
                        if (b.title.equalsIgnoreCase(search)) {
                            System.out.println("Found: " + b);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Book not found.");
                    break;
                case 4:
                    System.out.print("Enter title to remove: ");
                    String rem = scanner.nextLine();
                    boolean removed = books.removeIf(b -> b.title.equalsIgnoreCase(rem));
                    if (removed) System.out.println("Book removed successfully.");
                    else System.out.println("Book not found.");
                    break;
                case 5:
                    System.out.println("Exiting System...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
