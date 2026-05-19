class Employee {
    private int id;
    private String name;
    private double salary;
    private static int employeeCount = 0;
    private static int nextId = 1000;
    public static String companyName = "TechCorp";
    private static double totalSalary = 0;

   public Employee(String name, double salary) {
        this.id = nextId;
        nextId++;

        this.name = name;
        this.salary = salary;

        employeeCount++;
        totalSalary += salary;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        totalSalary = totalSalary - this.salary + salary;
        this.salary = salary;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public static double getTotalSalary() {
        return totalSalary;
    }

    public static double getAverageSalary() {
        if (employeeCount == 0) {
            return 0;
        }

        return totalSalary / employeeCount;
    }

    public void displayInfo() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
        System.out.println("Company: " + companyName);
        System.out.println("----------------------");
    }

    public static void changeCompanyName(String newName) {
        companyName = newName;
    }

    public void raiseSalary(double percent) {
        if (percent > 0) {
            double increase = this.salary * percent / 100;
            totalSalary += increase;
            this.salary += increase;
        }
    }

    /*
    Nếu không tạo object nào vẫn gọi được Employee.getAverageSalary(); vì đây là static method
    Static thuộc về class, không thuộc object.
    Nên có thể gọi trực tiếp bằng tên class: Employee.getAverageSalary() không cần tạo object.
    Lúc này: employeeCount = 0 nên method sẽ trả về 0.
    */
}