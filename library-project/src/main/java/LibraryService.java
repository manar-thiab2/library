import java.time.LocalDate;
import java.util.*;

public class LibraryService {
    private final BookService bookService;
    private final EmailService emailService;
    private final Map<String, User> users = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();
	public Object BookService;

    public LibraryService(BookService bookService, EmailService emailService) {
        this.bookService = bookService;
        this.emailService = emailService;
    }

    public void registerUser(String username) {
        if (!users.containsKey(username)) {
            users.put(username, new User(username));
        }
    }

    public boolean borrowBook(String username, String bookIsbn) {
        User user = users.get(username);
        if (user == null || !user.canBorrow()) {
            return false;
        }

        List<Book> books = bookService.getAllBooks();
        for (Book book : books) {
            if (book.getIsbn().equals(bookIsbn) && !book.isBorrowed()) {
                book.setBorrowed(true);
                LocalDate dueDate = LocalDate.now().plusDays(28);
                book.setDueDate(dueDate);
                user.borrowBook(bookIsbn);
                transactions.add(new Transaction(username, bookIsbn));
                return true;
            }
        }
        return false;
    }

    public List<Book> getOverdueBooks() {
        List<Book> overdue = new ArrayList<>();
        for (Book book : bookService.getAllBooks()) {
            if (book.isBorrowed() && LocalDate.now().isAfter(book.getDueDate())) {
                overdue.add(book);
            }
        }
        return overdue;
    }

    public void payFine(String username, double amount) {
        User user = users.get(username);
        if (user != null) {
            user.payFine(amount);
        }
    }

    public void sendReminders() {
        Map<String, Integer> overdueCount = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.isOverdue()) {
                overdueCount.merge(t.getUserId(), 1, Integer::sum);
            }
        }
        for (Map.Entry<String, Integer> entry : overdueCount.entrySet()) {
            String message = "You have " + entry.getValue() + " overdue book(s).";
            emailService.sendEmail(entry.getKey() + "@library.com", "Overdue Books Reminder", message);
        }
    }
}