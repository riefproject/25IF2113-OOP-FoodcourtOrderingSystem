package pujasera.model;

import java.util.*;

public class Order {
    public enum Status { DRAFT, PAID, CANCELLED }

    private final String id;
    private final Tenant tenant;
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();
    private Status status = Status.DRAFT;

    public Order(String id, Tenant tenant, Customer customer) {
        this.id = Objects.requireNonNull(id);
        this.tenant = Objects.requireNonNull(tenant);
        this.customer = Objects.requireNonNull(customer);
    }

    public void addItem(MenuItem item, int quantity) {
        boolean belongsToTenant = tenant.getMenuItems().stream()
                .anyMatch(m -> m.getCode().equals(item.getCode()));
        if (!belongsToTenant)
            throw new IllegalArgumentException("Item bukan milik tenant ini");

        for (OrderItem oi : items) {
            if (oi.getMenuItem().getCode().equals(item.getCode())) {
                oi.setQuantity(oi.getQuantity() + quantity);
                return;
            }
        }
        items.add(new OrderItem(item, quantity));
    }

    public void updateQuantity(String itemCode, int newQuantity) {
        items.stream()
                .filter(i -> i.getMenuItem().getCode().equals(itemCode))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Item tidak ditemukan"))
                .setQuantity(newQuantity);
    }

    public void removeItem(String itemCode) {
        items.removeIf(i -> i.getMenuItem().getCode().equals(itemCode));
    }

    public int calculateSubtotal() {
        return items.stream().mapToInt(OrderItem::getSubtotal).sum();
    }

    public void setStatus(Status status) { this.status = status; }

    public String getId() { return id; }
    public Tenant getTenant() { return tenant; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public Status getStatus() { return status; }
}
