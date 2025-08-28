package pujasera.app;

import pujasera.model.*;

import java.util.*;

import static pujasera.app.ConsoleUI.*;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Pujasera pujasera = seedPujasera();
            loop(pujasera);
        } catch (Exception e) {
            System.err.println("Terjadi kesalahan: " + e.getMessage());
        }
    }

    private static Pujasera seedPujasera() {
        Pujasera pj = new Pujasera("Pujasera POLBAN", "Jl. Gegerkalong Hilir");

        Tenant t1 = new Tenant("T01", "Nasgor Mpok Rina");
        t1.addMenuItem(new MenuItem("M001", "Nasi Goreng", 18000, "Food"));
        t1.addMenuItem(new MenuItem("M002", "Teh Manis", 6000, "Drink"));
        t1.addMenuItem(new MenuItem("M003", "Nasi Goreng Telur", 20000, "Food"));

        Tenant t2 = new Tenant("T02", "Bakso Yens");
        t2.addMenuItem(new MenuItem("M101", "Bakso", 15000, "Food"));
        t2.addMenuItem(new MenuItem("M102", "Es Teh", 7000, "Drink"));
        t2.addMenuItem(new MenuItem("M103", "Jus Jeruk", 10000, "Drink"));

        pj.addTenant(t1);
        pj.addTenant(t2);
        return pj;
    }

    private static void loop(Pujasera pj) {
        title("PUJASERA ORDER CONSOLE");
        printTenants(pj);

        Tenant tenant = askTenant(pj);
        Customer customer = askCustomer();

        Order order = new Order(newId("O"), tenant, customer);

        while (true) {
            section("MENU");
            printMenu(tenant);

            System.out.println("[A] Add item   [E] Edit qty   [R] Remove item");
            System.out.println("[V] View cart  [C] Checkout   [X] Cancel\n");
            System.out.printf("%-18s: ", "Pilih");
            String cmd = in.nextLine().trim().toUpperCase();

            switch (cmd) {
                case "A" -> addItemFlow(tenant, order);
                case "E" -> editQtyFlow(order);
                case "R" -> removeItemFlow(order);
                case "V" -> printCart(order);
                case "C" -> { if (checkoutFlow(order)) return; }
                case "X" -> { System.out.println("Order dibatalkan."); return; }
                default -> System.out.println("Perintah tidak valid.");
            }
        }
    }

    private static void addItemFlow(Tenant tenant, Order order) {
        String code = prompt(in, "Masukkan Kode Item");
        Optional<MenuItem> opt = tenant.findMenuItemByCode(code);
        if (opt.isEmpty()) {
            System.out.println("Item tidak ditemukan.");
            return;
        }
        int qty = promptInt(in, "Kuantitas", 1, 100);
        try {
            order.addItem(opt.get(), qty);
            System.out.println("Item ditambahkan.");
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }

    private static void editQtyFlow(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Cart kosong.");
            return;
        }
        printCart(order);
        String code = prompt(in, "Kode Item yang diubah");
        int qty = promptInt(in, "Kuantitas baru", 1, 100);
        try {
            order.updateQuantity(code, qty);
            System.out.println("Kuantitas terupdate.");
        } catch (Exception e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }

    private static void removeItemFlow(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Cart kosong.");
            return;
        }
        printCart(order);
        String code = prompt(in, "Kode Item yang dihapus");
        order.removeItem(code);
        System.out.println("Item dihapus (jika ada).");
    }

    private static boolean checkoutFlow(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Cart kosong.");
            return false;
        }
        printCart(order);
        int subtotal = order.calculateSubtotal();
        System.out.printf("%-18s: %d%n", "Subtotal", subtotal);

        int cash = promptInt(in, "Uang Diterima", subtotal, 1_000_000_000);
        int change = cash - subtotal;

        order.setStatus(Order.Status.PAID);

        Receipt receipt = Receipt.fromOrder(order, cash);
        section("RECEIPT");
        System.out.println(receipt.toText());
        return true;
    }

    // --- helpers ---
    private static Tenant askTenant(Pujasera pj) {
        while (true) {
            String id = prompt(in, "Pilih ID Tenant");
            Optional<Tenant> t = pj.findTenantById(id);
            if (t.isPresent()) return t.get();
            System.out.println("Tenant tidak ditemukan. Coba lagi.");
        }
    }

    private static Customer askCustomer() {
        String name = prompt(in, "Nama Customer");
        if (name.isBlank()) name = "Guest";
        return new Customer(newId("C"), name);
    }

    private static void printTenants(Pujasera pj) {
        section("DAFTAR TENANT");
        System.out.printf("%-6s  %-24s%n", "ID", "NAME");
        hr();
        for (Tenant t : pj.getTenants()) {
            System.out.printf("%-6s  %-24s%n", t.getId(), t.getName());
        }
    }

    private static void printMenu(Tenant tenant) {
        tableHeader();
        for (MenuItem m : tenant.getMenuItems()) {
            tableRow(m.getCode(), m.getName(), m.getPrice(), m.getCategory());
        }
    }

    private static void printCart(Order order) {
        section("KERANJANG (" + order.getTenant().getName() + ")");
        if (order.getItems().isEmpty()) {
            System.out.println("[empty]");
            return;
        }
        cartHeader();
        for (OrderItem i : order.getItems()) {
            cartRow(
                    i.getMenuItem().getCode(),
                    i.getMenuItem().getName(),
                    i.getQuantity(),
                    i.getLockedPrice(),
                    i.getSubtotal()
            );
        }
        hr();
        System.out.printf("%-6s  %-24s  %5s  %10s  %12d%n",
                "", "TOTAL", "", "", order.calculateSubtotal());
    }

    private static String newId(String prefix) {
        return prefix + System.currentTimeMillis();
    }
}
