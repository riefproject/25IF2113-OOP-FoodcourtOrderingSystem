package pujasera.model;

import java.time.*;
import java.util.stream.Collectors;

public class Receipt {
    private final String number;
    private final String tenantName;
    private final String customerName;
    private final String details;
    private final int subtotal;
    private final int cash;
    private final LocalDateTime timestamp;

    public Receipt(String number, String tenantName, String customerName,
                   String details, int subtotal, int cash, LocalDateTime timestamp) {
        this.number = number;
        this.tenantName = tenantName;
        this.customerName = customerName;
        this.details = details;
        this.subtotal = subtotal;
        this.cash = cash;
        this.timestamp = timestamp;
    }

    public static Receipt fromOrder(Order order, int cash) {
        String details = order.getItems().stream()
                .map(i -> String.format("%s x%d @%d = %d",
                        i.getMenuItem().getName(), i.getQuantity(), i.getLockedPrice(), i.getSubtotal()))
                .collect(Collectors.joining("\n"));

        return new Receipt(
                "RC-" + order.getId(),
                order.getTenant().getName(),
                order.getCustomer().getName(),
                details,
                order.calculateSubtotal(),
                cash,
                LocalDateTime.now()
        );
    }

    public String getNumber() { return number; }

    public String toText() {
        return "=== PUJASERA POLBAN ===\n" +
                "Tenant   : " + tenantName + "\n" +
                "Customer : " + customerName + "\n" +
                "Date     : " + timestamp + "\n" +
                "------------------------\n" +
                details + "\n" +
                "------------------------\n" +
                String.format("Subtotal : %d\n", subtotal) +
                "Payment  : " + (cash - subtotal > 0 ?
                String.format(" (Change: %d)", cash - subtotal) : "") + "\n" +
                "No       : " + number + "\n";
    }
}
