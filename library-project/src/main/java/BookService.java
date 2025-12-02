import java.util.*;
import java.util.stream.Collectors;

public class BookService {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (!SessionManager.getInstance().isLoggedIn()) {
            throw new SecurityException("Admin must be logged in to add books.");
        }
        books.add(book);
    }

    public List<Book> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String q = query.trim().toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q) ||
                             b.getAuthor().toLowerCase().contains(q) ||
                             b.getIsbn().equals(q))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}