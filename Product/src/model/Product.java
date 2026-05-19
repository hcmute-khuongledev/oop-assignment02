package model;

import util.ProductValidator;

public class Product {
    private String productCode;
    private String name;
    private double price;
    private int quantity;
    private Category category;
    private boolean discontinued = false;
    private static int counter = 1;
    private static int totalProducts = 0;
    private static double totalRevenue = 0;

    public Product() {
        this("Unknown", 0, 0);
    }

    public Product(String name, double price) {
        this(name, price, 0);
    }

    public Product(String name, double price, int quantity) {
        this.productCode = String.format("P-%04d", counter);
        counter++;

        if (ProductValidator.isValidName(name)) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }

        if (ProductValidator.isValidPrice(price)) {
            this.price = price;
        } else {
            this.price = 0;
        }

        if (ProductValidator.isValidQuantity(quantity)) {
            this.quantity = quantity;
        } else {
            this.quantity = 0;
        }

        totalProducts++;
    }

    public Product(String name, double price, int quantity, Category category) {
        this(name, price, quantity);
        this.category = category;
    }

    public String getProductCode() {
        return this.productCode;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public Category getCategory() {
        return this.category;
    }

    public void setName(String name) {
        if (ProductValidator.isValidName(name)) {
            this.name = name;
        } else {
            System.out.println("Product name is not valid.");
        }
    }

    public void setPrice(double price) {
        if (ProductValidator.isValidPrice(price)) {
            this.price = price;
        } else {
            System.out.println("Product price is not valid.");
        }
    }

    public void setQuantity(int quantity) {
        if (ProductValidator.isValidQuantity(quantity)) {
            this.quantity = quantity;
        } else {
            System.out.println("Product quantity is not valid.");
        }
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void sell(int amount) {
        if (this.discontinued) {
            System.out.println("Product is discontinued.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Quantity to sell must be > 0");
        } else if (amount > this.quantity) {
            System.out.println("Not enough stock in inventory");
        } else {
            this.quantity -= amount;
            totalRevenue += amount * this.price;
            System.out.println("Sale successful: " + amount + " units of " + this.name);
        }
    }

    public void restock(int amount) {

        if (amount > 0) {

            this.quantity += amount;

            System.out.println("Restock successful: " + amount + " units of " + this.name);

        } else {

            System.out.println("Quantity to restock must be > 0");
        }
    }

    public void applyPromotion(double discountPercent) {

        if (discountPercent > 0 && discountPercent <= 100) {
            this.price = this.price - (this.price * discountPercent / 100);
        }
    }

    public static void applyGlobalPromotion(Product[] products, double discountPercent) {
        for (Product product : products) {
            product.applyPromotion(discountPercent);
        }
    }

    public void discontinue() {
        this.discontinued = true;
    }

    public void displayInfo() {
        System.out.println("Code: " + this.productCode);
        System.out.println("Name: " + this.name);
        System.out.println("Price: " + this.price);
        System.out.println("Quantity: " + this.quantity);

        if (this.category != null) {
            System.out.println("Category: " + this.category.getCategoryName());
        }

        System.out.println("Discontinued: " + this.discontinued);
        System.out.println("----------------------");
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static String getStoreReport() {
        return "Total products: " + totalProducts + "\nTotal revenue: " + totalRevenue;
    }

    /*
    Không giảm totalProducts.
    Vì totalProducts đại diện cho: tổng số sản phẩm từng được tạo ra chứ không phải số sản phẩm còn kinh doanh.
    Nếu muốn quản lý sản phẩm còn hoạt động, nên tạo thêm biến khác như: activeProducts
    */

}