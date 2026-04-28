package Library.Model;

public class Author {
    private int authorId;
    private String name;
    private String country;
    private String email;

    private static int nextAuthorId = 1;

    public Author(String name, String country, String email) {
        this.authorId = nextAuthorId++;
        this.name = name;
        this.country = country;
        this.email = email;
    }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
