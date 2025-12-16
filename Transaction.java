package LibraryManagementSystem;


import java.time.LocalDate;

public class Transaction {
    private String bookID;
    private String memberID;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public Transaction(String bookID, String memberID, LocalDate borrowDate) {
        this.bookID = bookID;
        this.memberID = memberID;
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }
    public String getBookID() {
        return bookID;
    }
    public String getMemberID() {
        return memberID;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Book: " + bookID + ", Member: " + memberID +
                ", Borrowed: " + borrowDate +
                (returnDate == null ? "" : ", Returned: " + returnDate);
    }
}
