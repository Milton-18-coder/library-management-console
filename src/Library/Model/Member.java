package Library.Model;

import java.io.*;

public class Member extends Person {
    private String membershipDate;
    private int booksIssued;
    private double fine;

    public Member(String name, String phone, String email,
                  String address, String membershipDate) {
        super(name, phone, email, address);
        this.membershipDate = membershipDate;
    }

    public void display() {
        System.out.println("Member: " + name);
    }

    public String getMembershipDate() { return membershipDate; }
    public void setMembershipDate(String membershipDate) { this.membershipDate = membershipDate; }
    public int getBooksIssued() { return booksIssued; }
    public void setBooksIssued(int booksIssued) { this.booksIssued = booksIssued; }
    public double getFine() { return fine; }
    public void setFine(double fine) { this.fine = fine; }

    // File I/O 3Methods
    
    /**
     * Converts Member object to string format for file storage
     * Format: id|name|phone|email|address|membershipDate|booksIssued|fine
     */
    public String toFileFormat() {
        return id + "|" + name + "|" + phone + "|" + email + "|" + 
               address + "|" + membershipDate + "|" + booksIssued + "|" + fine;
    }
    
    /**
     * Creates a Member object from file format string
     */
    public static Member fromFileFormat(String data) {
        String[] parts = data.split("\\|");
        if (parts.length < 8) {
            System.out.println("Invalid member data format!");
            return null;
        }
        
        try {
            Member member = new Member(parts[1], parts[2], parts[3], 
                                      parts[4], parts[5]);
            member.id = Integer.parseInt(parts[0]);
            member.setBooksIssued(Integer.parseInt(parts[6]));
            member.setFine(Double.parseDouble(parts[7]));
            return member;
        } catch (NumberFormatException e) {
            System.out.println("Error parsing member data: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Saves member data to a file
     */
    public boolean saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(writer)) {
            bw.write(this.toFileFormat());
            bw.newLine();
            System.out.println("Member saved to file: " + filename);
            return true;
        } catch (IOException e) {
            System.out.println("Error saving member to file: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Reads member data from a file by line number
     */
    public static Member loadFromFile(String filename, int lineNumber) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int currentLine = 1;
            
            while ((line = reader.readLine()) != null) {
                if (currentLine == lineNumber) {
                    return fromFileFormat(line);
                }
                currentLine++;
            }
            System.out.println("Line " + lineNumber + " not found in file!");
            return null;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return null;
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Loads all members from a file
     */
    public static Member[] loadAllFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            // First, count the lines
            int count = 0;
            String line;
            BufferedReader countReader = new BufferedReader(new FileReader(filename));
            while ((line = countReader.readLine()) != null) {
                if (!line.trim().isEmpty()) count++;
            }
            countReader.close();
            
            if (count == 0) {
                System.out.println("No member records found in file!");
                return new Member[0];
            }
            
            // Read members into array
            Member[] members = new Member[count];
            int index = 0;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Member member = fromFileFormat(line);
                    if (member != null) {
                        members[index++] = member;
                    }
                }
            }
            System.out.println("Loaded " + index + " members from file!");
            return members;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return new Member[0];
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
            return new Member[0];
        }
    }
    
    /**
     * Writes member data to a file (overwrites existing content)
     */
    public static void writeToFile(String filename, Member[] members) {
        try (FileWriter writer = new FileWriter(filename);
             BufferedWriter bw = new BufferedWriter(writer)) {
            for (Member member : members) {
                if (member != null) {
                    bw.write(member.toFileFormat());
                    bw.newLine();
                }
            }
            System.out.println("Successfully wrote " + members.length + " members to file!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    
    /**
     * Deletes a member record from file by ID
     */
    public static void deleteMemberFromFile(String filename, int memberId) {
        try {
            File tempFile = new File(filename + ".tmp");
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (!line.isEmpty() && Integer.parseInt(parts[0]) != memberId) {
                    writer.write(line);
                    writer.newLine();
                } else if (Integer.parseInt(parts[0]) == memberId) {
                    found = true;
                }
            }
            reader.close();
            writer.close();
            
            if (found) {
                File originalFile = new File(filename);
                originalFile.delete();
                tempFile.renameTo(originalFile);
                System.out.println("Member with ID " + memberId + " deleted from file!");
            } else {
                tempFile.delete();
                System.out.println("Member with ID " + memberId + " not found in file!");
            }
        } catch (IOException e) {
            System.out.println("Error deleting member from file: " + e.getMessage());
        }
    }
}
