//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import model.Product;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product();

        // Constructor 2 tham số
        Product product2 = new Product("Laptop", 1500);

        // Constructor 3 tham số
        Product product3 = new Product("Phone", 800, 10);

        Product product4 = new Product("Mouse", 20, 50);

        product1.displayInfo();
        product2.displayInfo();
        product3.displayInfo();
        product4.displayInfo();

        product3.sell(3);
        product2.restock(20);
        product3.sell(1000);
        product3.applyPromotion(10);

        Product[] products = {
            product1, product2, product3, product4
        };

        Product.applyGlobalPromotion(products, 5);

        // Hiển thị sau giảm giá
        product3.displayInfo();

        // Báo cáo cửa hàng
        System.out.println(Product.getStoreReport());
        System.out.println(product1.getProductCode());
        System.out.println(product2.getProductCode());
        System.out.println(product3.getProductCode());
        System.out.println(product4.getProductCode());
    }
}