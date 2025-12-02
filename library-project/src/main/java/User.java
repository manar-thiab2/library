import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private double fineBalance = 0.0;
    private boolean canBorrow = true;
    private List<String> borrowedBooks = new ArrayList<>(); // لحفظ ISBNs

    public User(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }
    public double getFineBalance() { return fineBalance; }
    public boolean canBorrow() { return fineBalance <= 0; }
    public List<String> getBorrowedBooks() { return new ArrayList<>(borrowedBooks); }

    public void addFine(double amount) {
        this.fineBalance += amount;
    }

    public void payFine(double amount) {
        if (amount > fineBalance) amount = fineBalance;
        this.fineBalance -= amount;
    }

    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }
}