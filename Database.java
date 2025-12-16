package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Database {
    private List<Books> books = new ArrayList<>();
    private List<Users> users = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void addBook(Books book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }
    public void addUser(Users user) {
        users.add(user);
        System.out.println("New user: " + user);
    }
    public void listBooks() {
        books.forEach(System.out::println);
    }
    public void listUsers() {
        users.forEach(System.out::println);
    }
    public void borrowBook(String bookID, String memberID) {
        Books book = findBook(bookID);
        if (book == null || !book.isAvailable()) {
            System.out.println("Book unavailable");
            return;
        }
        book.setAvailable(false);
        transactions.add(new Transaction(bookID, memberID, java.time.LocalDate.now()));
        System.out.println("Book borrowed successfully!");
    }

    public void returnBook(String bookID) {
        Books books = findBook(bookID);
        if (books == null || books.isAvailable()) {
            System.out.println("Book not found or already returned.");
            return;
        }
        books.setAvailable(true);
        // Update transaction
        transactions.stream()
                .filter(t -> t.getBookID().equals(bookID) && t.getReturnDate() == null)
                .findFirst()
                .ifPresent(t -> t.setReturnDate(java.time.LocalDate.now()));

        System.out.println("Book returned successfully!");
    }
        private Books findBook(String ID) {
            return books.stream().filter(b -> b.getId().equals(ID)).findFirst().orElse(null);
    }
}