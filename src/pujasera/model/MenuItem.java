package pujasera.model;

public class MenuItem {
    private final String code;
    private String name;
    private int price;
    private String category;

    public MenuItem(String code, String name, int price, String category) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Code wajib diisi!");
        if (price <= 0)
            throw new IllegalArgumentException("Harga harus > 0");
        this.code = code;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getCategory() { return category; }

    public void setName(String name) { this.name = name; }
    public void setPrice(int price) {
        if (price <= 0)
            throw new IllegalArgumentException("Harga harus > 0");
        this.price = price;
    }
    public void setCategory(String category) { this.category = category; }
}
