package Library.transaction;

public class Return {
    private int returnId;
    private int bookId;
    private int memberId;
    private String returnDate;
    private double fineAmount;

    private static int nextReturnId = 1;

    public Return(int bookId, int memberId, String returnDate, double fineAmount) {
        this.returnId = nextReturnId++;
        this.bookId = bookId;
        this.memberId = memberId;
        this.returnDate = returnDate;
        this.fineAmount = fineAmount;
    }

    public int getReturnId() { return returnId; }
    public void setReturnId(int returnId) { this.returnId = returnId; }
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    
    public void display() {
        System.out.println("Return ID: " + returnId + " | Book ID: " + bookId + " | Member ID: " + memberId + 
                         " | Return Date: " + returnDate + " | Fine: $" + fineAmount);
    }
}
