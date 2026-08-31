import java.util.Scanner;
public class EmployeeDetails {
    int empId;
    String empName;
    double empSalary;

    public EmployeeDetails(int empId, String empName, double empSalary) {
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
    }
    void displayDetails(){
        System.out.println("Employee ID:" + empId);
        System.out.println("Employee Name:" + empName);
        System.out.println("Employee Salary:" + empSalary);
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Employee Name: ");
        String name = sc.next();
        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        EmployeeDetails emp = new EmployeeDetails(id, name, salary);
        emp.displayDetails();
    }
}
}
