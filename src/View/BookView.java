package View;
import Model.Book;
import java.util.List;

public class BookView {
    public void displayBook(Book book) {
        System.out.println("Book ID   : " + book.getId());
        System.out.println("Title     : " + book.getTitle());
        System.out.println("Author    : " + book.getAuthor());
        System.out.println("---------------------------");
    }

    public void displayAllBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book book : books) {
                displayBook(book);
            }
        }
    }
}

