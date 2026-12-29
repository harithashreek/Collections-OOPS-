import java.util.*;

class Employee {
    int ID;
    String Name;
    int Salary;

    Employee(int ID, String Name, int Salary) {
        this.ID = ID;
        this.Name = Name;
        this.Salary = Salary;
    }
}

class EmployeeManager {

    ArrayList<Employee> employee = new ArrayList<>();

    void addEmployee() {
        Employee e = new Employee(10847, "Haritha", 50000);
        employee.add(e);
    }

    void displayEmployee() {
        for (Employee e : employee) {
            System.out.println("Employee ID: " + e.ID);
            System.out.println("Employee Name: " + e.Name);
            System.out.println("Employee Salary: " + e.Salary);
        }
    }
}
class Company {
    public static void main(String[] args) {
        EmployeeManager emp = new EmployeeManager();

        emp.addEmployee();
        emp.displayEmployee();
    }
}
