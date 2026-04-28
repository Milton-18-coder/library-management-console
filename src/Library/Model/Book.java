package Library.Model;

import java.io.*;

public class Book {
    private int bookId;
    private String title;
    private String category;
    private String isbn;
    private int edition;
    private int year;
    private double price;
    private boolean available = true;
    private int publisherId; // link to Publisher

    private static int nextBookId = 1;
    private static int isbnCounter = 1000000;

    public Book(String title, String category,
                int edition, int year, double price, int publisherId) {
        this.bookId = nextBookId++;
        this.title = title;
        this.category = category;
        this.isbn = generateISBN();
        this.edition = edition;
        this.year = year;
        this.price = price;
        this.publisherId = publisherId;
    }

    // constructor used when loading from file to allow id and availability
    private Book(int bookId, String title, String category, String isbn,
                 int edition, int year, double price,
                 boolean available, int publisherId) {
        this.bookId = bookId;
        this.title = title;
        this.category = category;
        this.isbn = isbn;
        this.edition = edition;
        this.year = year;
        this.price = price;
        this.available = available;
        this.publisherId = publisherId;
        if (bookId >= nextBookId) {
            nextBookId = bookId + 1;
        }
        // also update isbnCounter from isbn if possible
        try {
            String[] parts = isbn.split("-");
            int num = Integer.parseInt(parts[2]);
            if (num >= isbnCounter) isbnCounter = num + 1;
        } catch (Exception e) {
            // ignore
        }
    }

    private static String generateISBN() {
        return "978-0-" + (isbnCounter++) + "-0";
    }

    public void display() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Category: " + category + 
                         " | ISBN: " + isbn + " | Edition: " + edition + " | Year: " + year + 
                         " | Price: $" + price + " | Available: " + available + " | PublisherID: " + publisherId);
    }

    public int getPublisherId() { return publisherId; }
    public void setPublisherId(int publisherId) { this.publisherId = publisherId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getEdition() { return edition; }
    public void setEdition(int edition) { this.edition = edition; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean status) { available = status; }

    // ---------- File I/O methods ----------
    /**
     * Convert to a pipe-delimited string including publisherId and availability
     */
    public String toFileFormat() {
        return bookId + "|" + title + "|" + category + "|" + isbn + "|" +
               edition + "|" + year + "|" + price + "|" + available + "|" + publisherId;
    }

    public static Book fromFileFormat(String data) {
        String[] parts = data.split("\\|");
        if (parts.length < 9) {
            System.out.println("Invalid book data format!");
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0]);
            String title = parts[1];
            String category = parts[2];
            String isbn = parts[3];
            int edition = Integer.parseInt(parts[4]);
            int year = Integer.parseInt(parts[5]);
            double price = Double.parseDouble(parts[6]);
            boolean available = Boolean.parseBoolean(parts[7]);
            int pubId = Integer.parseInt(parts[8]);
            return new Book(id, title, category, isbn, edition, year, price, available, pubId);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing book data: " + e.getMessage());
            return null;
        }
    }

    public boolean saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(writer)) {
            bw.write(this.toFileFormat());
            bw.newLine();
            System.out.println("Book saved to file: " + filename);
            return true;
        } catch (IOException e) {
            System.out.println("Error saving book to file: " + e.getMessage());
            return false;
        }
    }

    public static Book[] loadAllFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            int count = 0;
            String line;
            BufferedReader countReader = new BufferedReader(new FileReader(filename));
            while ((line = countReader.readLine()) != null) {
                if (!line.trim().isEmpty()) count++;
            }
            countReader.close();
            if (count == 0) {
                System.out.println("No book records found in file!");
                return new Book[0];
            }
            Book[] arr = new Book[count];
            int idx = 0;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Book b = fromFileFormat(line);
                    if (b != null) arr[idx++] = b;
                }
            }
            System.out.println("Loaded " + idx + " books from file!");
            return arr;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return new Book[0];
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
            return new Book[0];
        }
    }

    public static void writeToFile(String filename, Book[] books) {
        try (FileWriter writer = new FileWriter(filename);
             BufferedWriter bw = new BufferedWriter(writer)) {
            for (Book b : books) {
                if (b != null) {
                    bw.write(b.toFileFormat());
                    bw.newLine();
                }
            }
            System.out.println("Successfully wrote " + books.length + " books to file!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void deleteBookFromFile(String filename, int bookId) {
        try {
            File tempFile = new File(filename + ".tmp");
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (!line.isEmpty() && Integer.parseInt(parts[0]) != bookId) {
                    writer.write(line);
                    writer.newLine();
                } else if (Integer.parseInt(parts[0]) == bookId) {
                    found = true;
                }
            }
            reader.close();
            writer.close();

            if (found) {
                File originalFile = new File(filename);
                originalFile.delete();
                tempFile.renameTo(originalFile);
                System.out.println("Book with ID " + bookId + " deleted from file!");
            } else {
                tempFile.delete();
                System.out.println("Book with ID " + bookId + " not found in file!");
            }
        } catch (IOException e) {
            System.out.println("Error deleting book from file: " + e.getMessage());
        }
    }
}
