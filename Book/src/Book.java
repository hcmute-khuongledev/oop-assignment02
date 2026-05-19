public class Book {
    String title;
    String author;
    int year;
    double price;

    public Book() {
        this.title = "unknow";
        this.author = "unknow";
        this.year = 2000;
        this.price = 0;
    }

    public Book(String title, String author, int year, double price) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.year = 2026;
        this.price = 100000;
    }

    public void displayInfo() {
        System.out.println("Sách: " + this.title + " - Tác giả: " + this.author + " - Năm: " + this.year + " - Giá: " + this.price);
    }

    public void applyDiscount(double percentage) {
        this.price = this.price - (this.price * percentage / 100);
    }
}
