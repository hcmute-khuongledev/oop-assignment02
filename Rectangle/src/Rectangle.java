class Rectangle {
    double width;
    double height;

    public Rectangle() {
        this.width = 1;
        this.height = 1;
    }

    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(Rectangle other) {
        this.width = other.width;
        this.height = other.height;
    }

    public double getArea() {
        return this.width * this.height;
    }

    public double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    public boolean isSquare() {
        return this.width == this.height;
    }

    public void displayInfo() {
        System.out.println("Width = " + this.width);
        System.out.println("Height = " + this.height);
        System.out.println("Area = " + this.getArea());
        System.out.println("Perimeter = " + this.getPerimeter());
        System.out.println("Is Square? " + this.isSquare());
        System.out.println("----------------------");
    }

    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    // Trong Java, constructor được phân biệt bằng:
    //     Số lượng tham số
    //     Kiểu dữ liệu tham số
    //     Thứ tự tham số
    // Java không phân biệt tên biến trong constructor, chỉ dựa vào kiểu và số lượng tham số để xác định constructor nào được gọi.
}