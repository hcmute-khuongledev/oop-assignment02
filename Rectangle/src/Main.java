public class Main {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle();
        Rectangle rectangle2 = new Rectangle(5);
        Rectangle rectangle3 = new Rectangle(4, 6);
        Rectangle rectangle4 = new Rectangle(rectangle3);
        System.out.println("Rectangle 1:");
        rectangle1.displayInfo();

        System.out.println("Rectangle 2:");
        rectangle2.displayInfo();

        System.out.println("Rectangle 3:");
        rectangle3.displayInfo();

        System.out.println("Rectangle 4 (copy from 3):");
        rectangle4.displayInfo();

        System.out.println("Scale rectangle 3");
        rectangle3.scale(2);
        rectangle3.displayInfo();
    }
}