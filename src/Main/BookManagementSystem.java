package Main;
import Model.Book;
import View.BookView;
import Controller.BookController;
import java.util.Scanner;

public class BookManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookView view = new BookView();
        BookController controller = new BookController(view);

        int choice;

        do {
            System.out.println("\n📚 Book Management System");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();

                    Book newBook = new Book(id, title, author);
                    controller.addBook(newBook);
                    System.out.println("✅ Book added successfully!");
                    break;

                case 2:
                    System.out.println("\n📖 All Books:");
                    controller.displayBooks();
                    break;

                case 3:
                    System.out.println("Exiting system... 👋");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }

        } while (choice != 3);

        scanner.close();
    }
}

