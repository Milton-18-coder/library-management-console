package Library.Main;

import Library.Model.*;
import Library.LibrarySerivice.LibraryService;
import Library.transaction.*;
import Library.Database.DatabaseConnection;
import java.util.Scanner;
import java.util.InputMismatchException;

public class MainApp {
    public static void main(String[] args) {
        // Initialize database
        DatabaseConnection.initializeDatabase();

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();
        // Data is now persisted in SQLite database.

        try {
            while (true) {
                System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");
                System.out.println("1. Add Book");
                System.out.println("2. Show Books");
                System.out.println("3. Add Member");
                System.out.println("4. Show Members");
                System.out.println("5. Add Publisher");
                System.out.println("6. Show Publishers");
                System.out.println("7. Issue Book");
                System.out.println("8. Return Book");
                System.out.println("9. Show Issues");
                System.out.println("10. Show Returns");
                System.out.println("11. Add Author");
                System.out.println("12. Show Authors");
                System.out.println("13. Add Librarian");
                System.out.println("14. Show Librarians");
                System.out.println("15. Exit");
                System.out.print("Enter choice: ");

                try {
                    int ch = sc.nextInt();

                    if (ch == 1) {
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter Edition: ");
                        int edition = sc.nextInt();
                        System.out.print("Enter Year: ");
                        int year = sc.nextInt();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        // list existing publishers
                        if (!service.getPublishers().isEmpty()) {
                            System.out.println("Existing publishers:");
                            service.showPublishers();
                        }
                        System.out.print("Enter Publisher ID (or 0 to skip): ");
                        int pubId = sc.nextInt();

                        if (pubId != 0 && service.findPublisher(pubId) == null) {
                            System.out.println("✗ Publisher not found. Book will use ID 0.");
                        }
                        Book b = new Book(title, category, edition, year, price, pubId);
                        service.addBook(b);
                        System.out.println(
                                "✓ Book added successfully! Assigned ID: " + b.getBookId() + " | ISBN: " + b.getIsbn());
                    } else if (ch == 2) {
                        service.showBooks();
                    } else if (ch == 3) {
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();
                        System.out.print("Enter Membership Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        Member m = new Member(name, phone, email, address, date);
                        service.addMember(m);
                        System.out.println("✓ Member added successfully! Assigned ID: " + m.getId());
                    } else if (ch == 4) {
                        service.showMembers();
                    } else if (ch == 5) {
                        sc.nextLine();
                        System.out.print("Enter Publisher Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter Publisher Address: ");
                        String paddr = sc.nextLine();
                        System.out.print("Enter Publisher Phone: ");
                        String pphone = sc.nextLine();
                        Publisher p = new Publisher(pname, paddr, pphone);
                        service.addPublisher(p);
                        System.out.println("✓ Publisher added successfully! Assigned ID: " + p.getPublisherId());
                    } else if (ch == 6) {
                        service.showPublishers();
                    } else if (ch == 7) {
                        System.out.print("Enter Book ID: ");
                        int bookId = sc.nextInt();
                        System.out.print("Enter Member ID: ");
                        int memberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Issue Date (YYYY-MM-DD): ");
                        String issueDate = sc.nextLine();
                        System.out.print("Enter Due Date (YYYY-MM-DD): ");
                        String dueDate = sc.nextLine();

                        Book book = service.findBook(bookId);
                        Member member = service.findMember(memberId);

                        if (book == null) {
                            System.out.println("✗ Book not found!");
                        } else if (member == null) {
                            System.out.println("✗ Member not found!");
                        } else if (!book.isAvailable()) {
                            System.out.println("✗ Book is not available!");
                        } else {
                            Issue issue = new Issue(bookId, memberId, issueDate, dueDate);
                            service.addIssue(issue);
                            book.setAvailable(false);
                            member.setBooksIssued(member.getBooksIssued() + 1);
                            service.updateBook(book);
                            service.updateMember(member);
                            System.out.println("✓ Book issued successfully! Issue ID: " + issue.getIssueId());
                        }
                    } else if (ch == 8) {
                        System.out.print("Enter Book ID: ");
                        int bookId2 = sc.nextInt();
                        System.out.print("Enter Member ID: ");
                        int memberId2 = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Return Date (YYYY-MM-DD): ");
                        String returnDate = sc.nextLine();
                        System.out.print("Enter Fine Amount: ");
                        double fine = sc.nextDouble();

                        Book book2 = service.findBook(bookId2);
                        Member member2 = service.findMember(memberId2);

                        if (book2 == null) {
                            System.out.println("✗ Book not found!");
                        } else if (member2 == null) {
                            System.out.println("✗ Member not found!");
                        } else {
                            Return ret = new Return(bookId2, memberId2, returnDate, fine);
                            service.addReturn(ret);
                            book2.setAvailable(true);
                            member2.setFine(member2.getFine() + fine);
                            service.updateBook(book2);
                            service.updateMember(member2);
                            System.out.println("✓ Book returned successfully! Return ID: " + ret.getReturnId());
                        }
                    } else if (ch == 9) {
                        service.showIssues();
                    } else if (ch == 10) {
                        service.showReturns();
                    } else if (ch == 11) {
                        sc.nextLine();
                        System.out.print("Enter Author Name: ");
                        String aname = sc.nextLine();
                        System.out.print("Enter Author Country: ");
                        String acountry = sc.nextLine();
                        System.out.print("Enter Author Email: ");
                        String aemail = sc.nextLine();
                        Author author = new Author(aname, acountry, aemail);
                        service.addAuthor(author);
                        System.out.println("✓ Author added successfully! Author ID: " + author.getAuthorId());
                    } else if (ch == 12) {
                        service.showAuthors();
                    } else if (ch == 13) {
                        sc.nextLine();
                        System.out.print("Enter Librarian Name: ");
                        String lname = sc.nextLine();
                        System.out.print("Enter Librarian Phone: ");
                        String lphone = sc.nextLine();
                        System.out.print("Enter Librarian Email: ");
                        String lemail = sc.nextLine();
                        System.out.print("Enter Librarian Address: ");
                        String laddress = sc.nextLine();
                        System.out.print("Enter Librarian Shift: ");
                        String lshift = sc.nextLine();
                        System.out.print("Enter Librarian Salary: ");
                        double lsalary = sc.nextDouble();
                        Librarian librarian = new Librarian(lname, lphone, lemail, laddress, lshift, lsalary);
                        service.addLibrarian(librarian);
                        System.out.println("✓ Librarian added successfully! ID: " + librarian.getId());
                    } else if (ch == 14) {
                        service.showLibrarians();
                    } else if (ch == 15) {
                        System.out.println("Thank you for using Library Management System!");
                        break;
                    } else {
                        System.out.println("✗ Invalid choice!");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("✗ Invalid input! Please enter a valid number.");
                    sc.nextLine();
                }
            }
        } finally {
            sc.close();
        }
    }
}
