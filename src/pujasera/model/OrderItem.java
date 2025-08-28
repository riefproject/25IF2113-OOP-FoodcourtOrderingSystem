package pujasera.model;

public class OrderItem {
    private final MenuItem menuItem;
    private int quantity;
    private final int lockedPrice;

    public OrderItem(MenuItem menuItem, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity harus >= 1");
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.lockedPrice = menuItem.getPrice();
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }
    public int getLockedPrice() { return lockedPrice; }
    public int getSubtotal() { return lockedPrice * quantity; }

    public void setQuantity(int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity harus >= 1");
        this.quantity = quantity;
    }

}
