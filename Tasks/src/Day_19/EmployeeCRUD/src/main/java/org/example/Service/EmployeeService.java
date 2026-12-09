package org.example.Service;

import org.example.DAO.EmployeeDAO;
import org.example.Entity.Employee;

import java.sql.SQLException;

public class EmployeeService {
    private EmployeeDAO employeeDAO = null;

    public EmployeeService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    public boolean addEmployee(Employee employee) throws SQLException {
        return employeeDAO.addEmployee(employee);
    }

    public boolean removeEmployeeById(int id) throws SQLException{
        return employeeDAO.removeEmployeeById(id);
    }

    public void displayAllEmployees(){
        employeeDAO.displayAllEmployees();
    }

    public Employee searchEmployeeById(int id){
        return employeeDAO.searchEmployeeById(id);
    }
}
