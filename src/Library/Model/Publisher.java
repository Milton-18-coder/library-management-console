package Library.Model;

import java.io.*;

public class Publisher {
    private int publisherId;
    private String name;
    private String address;
    private String phone;

    private static int nextPublisherId = 1;

    public Publisher(String name, String address, String phone) {
        this.publisherId = nextPublisherId++;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    // private constructor for file loading
    private Publisher(int publisherId, String name, String address, String phone) {
        this.publisherId = publisherId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        if (publisherId >= nextPublisherId) {
            nextPublisherId = publisherId + 1;
        }
    }

    public int getPublisherId() { return publisherId; }
    public void setPublisherId(int publisherId) { this.publisherId = publisherId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public void display() {
        System.out.println("Publisher ID: " + publisherId + " | Name: " + name +
                           " | Address: " + address + " | Phone: " + phone);
    }

    // ---------- File I/O ----------
    public String toFileFormat() {
        return publisherId + "|" + name + "|" + address + "|" + phone;
    }

    public static Publisher fromFileFormat(String data) {
        String[] parts = data.split("\\|");
        if (parts.length < 4) {
            System.out.println("Invalid publisher data format!");
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String address = parts[2];
            String phone = parts[3];
            return new Publisher(id, name, address, phone);
        } catch (NumberFormatException e) {
            System.out.println("Error parsing publisher data: " + e.getMessage());
            return null;
        }
    }

    public boolean saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(writer)) {
            bw.write(this.toFileFormat());
            bw.newLine();
            System.out.println("Publisher saved to file: " + filename);
            return true;
        } catch (IOException e) {
            System.out.println("Error saving publisher: " + e.getMessage());
            return false;
        }
    }

    public static Publisher[] loadAllFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            int count = 0;
            String line;
            BufferedReader countReader = new BufferedReader(new FileReader(filename));
            while ((line = countReader.readLine()) != null) {
                if (!line.trim().isEmpty()) count++;
            }
            countReader.close();
            if (count == 0) {
                System.out.println("No publisher records found in file!");
                return new Publisher[0];
            }
            Publisher[] arr = new Publisher[count];
            int idx = 0;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Publisher p = fromFileFormat(line);
                    if (p != null) arr[idx++] = p;
                }
            }
            System.out.println("Loaded " + idx + " publishers from file!");
            return arr;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return new Publisher[0];
        } catch (IOException e) {
            System.out.println("Error reading publisher file: " + e.getMessage());
            return new Publisher[0];
        }
    }

    public static void writeToFile(String filename, Publisher[] pubs) {
        try (FileWriter writer = new FileWriter(filename);
             BufferedWriter bw = new BufferedWriter(writer)) {
            for (Publisher p : pubs) {
                if (p != null) {
                    bw.write(p.toFileFormat());
                    bw.newLine();
                }
            }
            System.out.println("Successfully wrote " + pubs.length + " publishers to file!");
        } catch (IOException e) {
            System.out.println("Error writing publisher file: " + e.getMessage());
        }
    }

    public static void deletePublisherFromFile(String filename, int publisherId) {
        try {
            File tempFile = new File(filename + ".tmp");
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (!line.isEmpty() && Integer.parseInt(parts[0]) != publisherId) {
                    writer.write(line);
                    writer.newLine();
                } else if (Integer.parseInt(parts[0]) == publisherId) {
                    found = true;
                }
            }
            reader.close();
            writer.close();
            if (found) {
                File original = new File(filename);
                original.delete();
                tempFile.renameTo(original);
                System.out.println("Publisher with ID " + publisherId + " deleted from file!");
            } else {
                tempFile.delete();
                System.out.println("Publisher with ID " + publisherId + " not found!");
            }
        } catch (IOException e) {
            System.out.println("Error deleting publisher: " + e.getMessage());
        }
    }
}
