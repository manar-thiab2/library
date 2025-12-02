import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BookServiceTest {
    private BookService bookService;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        bookService = new BookService();
        authService = new AuthService();
        authService.logout();
    }

    @Test
    void testAddBookWithLogin() {
        System.out.println("✅ Adding book after login");
        authService.login("admin", "admin123");
        bookService.addBook(new Book("111", "Java Core", "John Doe"));
        assertEquals(1, bookService.getAllBooks().size());
        System.out.println("✅ Book added successfully!");
    }

    @Test
    void testSearchBook() {
        System.out.println("✅ Searching for 'Java'");
        authService.login("admin", "admin123");
        bookService.addBook(new Book("111", "Java Core", "John Doe"));
        List<Book> results = bookService.search("Java");
        assertEquals(1, results.size());
        assertTrue(results.get(0).getTitle().toLowerCase().contains("java"));
        System.out.println("✅ Found: " + results.get(0).getTitle());
    }

    @Test
    void testAddBookWithoutLogin() {
        System.out.println("✅ Trying to add book without login");
        SecurityException ex = assertThrows(SecurityException.class, () -> {
            bookService.addBook(new Book("222", "Python Guide", "Jane Smith"));
        });
        System.out.println("✅ Correctly blocked: " + ex.getMessage());
    }
}