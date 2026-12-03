package Day_15;

import java.util.Objects;

class Employee
{
    int employeeId;
    String employeeName;
    String department;

    public Employee(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }


    @Override
    public int hashCode() {
        return Objects.hash(employeeId, employeeName, department);
    }
}
