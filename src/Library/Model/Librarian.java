package Library.Model;

public class Librarian extends Person {
    private String shift;
    private double salary;

    public Librarian(String name, String phone, String email,
                     String address, String shift, double salary) {
        super(name, phone, email, address);
        this.shift = shift;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Librarian: " + name);
    }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
