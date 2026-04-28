package Library.transaction;

public class Issue {
    private int issueId;
    private int bookId;
    private int memberId;
    private String issueDate;
    private String dueDate;

    private static int nextIssueId = 1;

    public Issue(int bookId, int memberId, String issueDate, String dueDate) {
        this.issueId = nextIssueId++;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public int getIssueId() { return issueId; }
    public void setIssueId(int issueId) { this.issueId = issueId; }
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }
    public String getIssueDate() { return issueDate; }
    public void setIssueDate(String issueDate) { this.issueDate = issueDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    
    public void display() {
        System.out.println("Issue ID: " + issueId + " | Book ID: " + bookId + " | Member ID: " + memberId + 
                         " | Issue Date: " + issueDate + " | Due Date: " + dueDate);
    }
}
