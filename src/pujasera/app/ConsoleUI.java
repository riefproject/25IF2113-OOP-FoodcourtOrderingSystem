package pujasera.app;

import java.util.Scanner;

public final class ConsoleUI {
    private ConsoleUI() {}

    public static void title(String text) {
        String line = repeat('=', Math.max(30, text.length() + 8));
        System.out.println();
        System.out.println(line);
        System.out.println(center(text, line.length()));
        System.out.println(line);
    }

    public static void section(String text) {
        String line = repeat('-', Math.max(16, text.length() + 8));
        System.out.println();
        System.out.println(line);
        System.out.println(center(text, line.length()));
        System.out.println(line);
    }

    public static void hr() { System.out.println(repeat('-', 72)); }

    public static String prompt(Scanner in, String label) {
        System.out.printf("%-18s: ", label);
        return in.nextLine().trim();
    }

    public static int promptInt(Scanner in, String label, int min, int max) {
        while (true) {
            System.out.printf("%-18s: ", label);
            try {
                int v = Integer.parseInt(in.nextLine().trim());
                if (v < min || v > max) throw new NumberFormatException();
                return v;
            } catch (NumberFormatException e) {
                System.out.printf("Masukkan angka %d s.d. %d.%n", min, max);
            }
        }
    }

    public static void tableHeader() {
        System.out.printf("%-6s  %-24s  %10s  %-10s%n",
                "CODE", "NAME", "PRICE", "CATEGORY");
        hr();
    }

    public static void tableRow(String code, String name, int price, String cat) {
        System.out.printf("%-6s  %-24s  %10d  %-10s%n",
                code, name, price, cat);
    }

    public static void cartHeader() {
        System.out.printf("%-6s  %-24s  %5s  %10s  %12s%n",
                "CODE", "NAME", "QTY", "PRICE", "SUBTOTAL");
        hr();
    }

    public static void cartRow(String code, String name, int qty, int price, int subtotal) {
        System.out.printf("%-6s  %-24s  %5d  %10d  %12d%n",
                code, name, qty, price, subtotal);
    }

    // helpers
    private static String center(String s, int width) {
        if (s.length() >= width) return s;
        int pad = (width - s.length()) / 2;
        return repeat(' ', pad) + s;
    }
    private static String repeat(char c, int n) {
        return String.valueOf(c).repeat(Math.max(0, n));
    }
}
