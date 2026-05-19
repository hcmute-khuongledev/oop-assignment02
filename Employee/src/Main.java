
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Nguyen Van A", 1000);
        Employee employee2 = new Employee("Tran Van B", 2000);
        Employee employee3 = new Employee("Le Van C", 3000);

        employee1.displayInfo();
        employee2.displayInfo();
        employee3.displayInfo();

        System.out.println("Total Employees: " + Employee.getEmployeeCount());
        System.out.println("Total Salary: " + Employee.getTotalSalary());
        System.out.println("Average Salary: " + Employee.getAverageSalary());

        employee1.setSalary(5000);
        System.out.println("\nAfter change employee1's salary:");
        System.out.println("Total Salary: " + Employee.getTotalSalary());
        System.out.println("Average Salary: " + Employee.getAverageSalary());

        employee2.raiseSalary(10);
        System.out.println("\nAfter raising employee2's salary by 10%:");
        System.out.println("Total Salary: " + Employee.getTotalSalary());

        Employee.changeCompanyName("NewTech");
        System.out.println("\nAfter change company name:");
        employee1.displayInfo();
        employee2.displayInfo();
        employee3.displayInfo();
    }
}