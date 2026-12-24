package com.voidsyntax.coffeehub.util;

import java.util.Locale;

import javafx.scene.control.Label;

/**
 * Utility untuk menentukan ikon dan gaya badge kategori secara otomatis
 * berdasarkan nama kategori.
 */
public final class CategoryStyleUtil {

    private CategoryStyleUtil() {
    }

    /**
     * Mengembalikan emoji ikon yang sesuai untuk nama kategori.
     */
    public static String getIcon(String categoryName) {
        if (categoryName == null || categoryName.isBlank()
                || "Tanpa Kategori".equalsIgnoreCase(categoryName.trim())) {
            return "";
        }

        String lower = categoryName.toLowerCase(Locale.ROOT).trim();

        if (lower.contains("non-coffee") || lower.contains("non coffee") || lower.contains("noncoffee")) {
            return "🍵";
        }
        if (lower.contains("tea") || lower.contains("teh") || lower.contains("matcha")
                || lower.contains("oolong") || lower.contains("chai")) {
            return "🍵";
        }
        if (lower.contains("coffee") || lower.contains("kopi") || lower.contains("espresso")
                || lower.contains("latte") || lower.contains("cappuccino") || lower.contains("americano")
                || lower.contains("mocha") || lower.contains("macchiato")) {
            return "☕";
        }
        if (lower.contains("pastry") || lower.contains("bakery") || lower.contains("roti")
                || lower.contains("bread") || lower.contains("croissant") || lower.contains("toast")
                || lower.contains("sandwich") || lower.contains("waffle") || lower.contains("pancake")) {
            return "🥐";
        }
        if (lower.contains("cake") || lower.contains("kue") || lower.contains("dessert")
                || lower.contains("brownies") || lower.contains("cookie") || lower.contains("tart")
                || lower.contains("pudding")) {
            return "🍰";
        }
        if (lower.contains("ice cream") || lower.contains("es krim") || lower.contains("gelato")
                || lower.contains("sundae")) {
            return "🍨";
        }
        if (lower.contains("chocolate") || lower.contains("coklat") || lower.contains("cokelat")
                || lower.contains("choco") || lower.contains("cocoa")) {
            return "🍫";
        }
        if (lower.contains("juice") || lower.contains("jus") || lower.contains("smoothie")
                || lower.contains("fruit") || lower.contains("buah")) {
            return "🧃";
        }
        if (lower.contains("milk") || lower.contains("susu") || lower.contains("shake")
                || lower.contains("frappe") || lower.contains("boba") || lower.contains("bubble")) {
            return "🥤";
        }
        if (lower.contains("soda") || lower.contains("sparkling") || lower.contains("mocktail")
                || lower.contains("squash") || lower.contains("drink") || lower.contains("minuman")
                || lower.contains("beverage")) {
            return "🍹";
        }
        if (lower.contains("snack") || lower.contains("camilan") || lower.contains("cemilan")
                || lower.contains("fries") || lower.contains("kentang") || lower.contains("chip")) {
            return "🍟";
        }
        if (lower.contains("food") || lower.contains("makanan") || lower.contains("meal")
                || lower.contains("rice") || lower.contains("nasi") || lower.contains("pasta")
                || lower.contains("burger")) {
            return "🍽️";
        }

        return "🏷️";
    }

    /**
     * Mengembalikan style CSS badge yang sesuai untuk nama kategori.
     */
    public static String getBadgeStyle(String categoryName) {
        String base = "-fx-font-weight: bold; -fx-font-size: 11px; -fx-padding: 3 9; "
                + "-fx-background-radius: 8; -fx-border-radius: 8; ";

        if (categoryName == null || categoryName.isBlank()
                || "Tanpa Kategori".equalsIgnoreCase(categoryName.trim())) {
            return "-fx-background-color: #F3F4F6; -fx-text-fill: #6B7280; "
                    + "-fx-font-size: 11px; -fx-padding: 3 9; -fx-background-radius: 8;";
        }

        String lower = categoryName.toLowerCase(Locale.ROOT).trim();

        if (lower.contains("non-coffee") || lower.contains("non coffee") || lower.contains("noncoffee")
                || lower.contains("tea") || lower.contains("teh") || lower.contains("matcha")
                || lower.contains("oolong") || lower.contains("chai")) {
            return base + "-fx-background-color: #ECFDF5; -fx-text-fill: #047857; -fx-border-color: #A7F3D0;";
        }
        if (lower.contains("coffee") || lower.contains("kopi") || lower.contains("espresso")
                || lower.contains("latte") || lower.contains("cappuccino") || lower.contains("americano")
                || lower.contains("mocha") || lower.contains("macchiato")) {
            return base + "-fx-background-color: #FAF4ED; -fx-text-fill: #56301F; -fx-border-color: #E8D8C8;";
        }
        if (lower.contains("pastry") || lower.contains("bakery") || lower.contains("roti")
                || lower.contains("bread") || lower.contains("croissant") || lower.contains("toast")
                || lower.contains("sandwich") || lower.contains("waffle") || lower.contains("pancake")
                || lower.contains("food") || lower.contains("makanan") || lower.contains("meal")
                || lower.contains("rice") || lower.contains("nasi") || lower.contains("pasta")
                || lower.contains("burger")) {
            return base + "-fx-background-color: #FFF7ED; -fx-text-fill: #C2410C; -fx-border-color: #FED7AA;";
        }
        if (lower.contains("cake") || lower.contains("kue") || lower.contains("dessert")
                || lower.contains("brownies") || lower.contains("cookie") || lower.contains("tart")
                || lower.contains("pudding") || lower.contains("ice cream") || lower.contains("es krim")
                || lower.contains("gelato") || lower.contains("sundae")) {
            return base + "-fx-background-color: #FDF2F8; -fx-text-fill: #BE185D; -fx-border-color: #FBCFE8;";
        }
        if (lower.contains("chocolate") || lower.contains("coklat") || lower.contains("cokelat")
                || lower.contains("choco") || lower.contains("cocoa")) {
            return base + "-fx-background-color: #FAF4ED; -fx-text-fill: #6B3E26; -fx-border-color: #E6CCB2;";
        }
        if (lower.contains("juice") || lower.contains("jus") || lower.contains("smoothie")
                || lower.contains("fruit") || lower.contains("buah")
                || lower.contains("snack") || lower.contains("camilan") || lower.contains("cemilan")
                || lower.contains("fries") || lower.contains("kentang") || lower.contains("chip")) {
            return base + "-fx-background-color: #FEFCE8; -fx-text-fill: #A16207; -fx-border-color: #FEF08A;";
        }
        if (lower.contains("milk") || lower.contains("susu") || lower.contains("shake")
                || lower.contains("frappe") || lower.contains("boba") || lower.contains("bubble")) {
            return base + "-fx-background-color: #EFF6FF; -fx-text-fill: #1D4ED8; -fx-border-color: #BFDBFE;";
        }
        if (lower.contains("soda") || lower.contains("sparkling") || lower.contains("mocktail")
                || lower.contains("squash") || lower.contains("drink") || lower.contains("minuman")
                || lower.contains("beverage")) {
            return base + "-fx-background-color: #ECFEFF; -fx-text-fill: #0E7490; -fx-border-color: #A5F3FC;";
        }

        return base + "-fx-background-color: #F5EBE1; -fx-text-fill: #70452F; -fx-border-color: #E8D8C8;";
    }

    /**
     * Menerapkan teks (dengan ikon otomatis) dan gaya badge pada Label kategori.
     */
    public static void applyBadge(Label badge, String categoryName) {
        if (badge == null) return;
        String displayName = (categoryName == null || categoryName.isBlank()) ? "Tanpa Kategori" : categoryName.trim();
        String icon = getIcon(displayName);
        badge.setText(icon.isEmpty() ? displayName : icon + " " + displayName);
        badge.setStyle(getBadgeStyle(displayName));
    }
}
