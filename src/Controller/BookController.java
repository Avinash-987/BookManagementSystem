package Controller;
import Model.Book;
import View.BookView;
import java.util.ArrayList;
import java.util.List;

public class BookController {
    private List<Book> bookList = new ArrayList<>();
    private BookView view;

    public BookController(BookView view) {
        this.view = view;
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public void displayBooks() {
        view.displayAllBooks(bookList);
    }
}

