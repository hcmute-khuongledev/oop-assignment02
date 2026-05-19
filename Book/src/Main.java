
public class Main {
    public static void main(String[] args) {
        Book book1 = new Book();
        book1.displayInfo();

        Book book2 = new Book("OOP", "HCMUTE", 2005, 550000);
        book2.displayInfo();

        Book book3 = new Book("Java", "HCMUTE");
        book3.applyDiscount(10);
        book3.displayInfo();
    }
}