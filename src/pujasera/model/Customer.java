package pujasera.model;

public class Customer {
    private final String id;
    private String name;

    public Customer(String id, String name) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID Wajib diisi!");
        this.id = id; this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
