import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LibraryServiceTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private LibraryService libraryService; // ← لا تعمليه يدويًا!

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // ← مهم جدًا

        // لا تنشئي LibraryService يدويًا — اتركيه لـ @InjectMocks
    }

    @Test
    void testSendReminders() {
        // 1. تسجيل مستخدم
        libraryService.registerUser("ali");

        // 2. إضافة كتاب
        AuthService auth = new AuthService();
        auth.login("admin", "admin123");
        libraryService.BookService.addBook(new Book("111", "Java Guide", "Ali"));
        auth.logout();

        // 3. استعارة الكتاب
        libraryService.borrowBook("ali", "111");

        // 4. جعل الكتاب متأخرًا
        Book book = libraryService.BookService.getAllBooks().get(0);
        book.setDueDate(LocalDate.now().minusDays(1));

        // 5. إرسال التذكير
        libraryService.sendReminders();

        // 6. التحقق باستخدام Mockito
        verify(emailService).sendEmail(
            eq("ali@library.com"),
            eq("Overdue Books Reminder"),
            eq("You have 1 overdue book(s).")
        );
    }
}