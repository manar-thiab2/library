import java.time.LocalDate;

public class Transaction {
    private String userId;
    private String bookIsbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Transaction(String userId, String bookIsbn) {
        this.userId = userId;
        this.bookIsbn = bookIsbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(28);
    }

    // Getters
    public String getUserId() { return userId; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }
}