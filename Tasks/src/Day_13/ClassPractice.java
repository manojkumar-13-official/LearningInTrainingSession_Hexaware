package Day_13;

public class ClassPractice {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setName("Mano");
        emp.setDepartment("Development");
        emp.setSalary(3000.00);
        System.out.println(emp.toString());
        Employee emp2 = new Employee("Kumar","Design",2500.00);
        System.out.println(emp2.toString());
    }
}
class Employee{
    private String name;
    private String department;
    private double salary;

    public Employee() {
        name = "None";
        department = "N/A";
        salary = 0.00;
    }

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Name = " + name + ' ' + ", Department = " + department + ' ' + ", Salary = " + salary;
    }
}
