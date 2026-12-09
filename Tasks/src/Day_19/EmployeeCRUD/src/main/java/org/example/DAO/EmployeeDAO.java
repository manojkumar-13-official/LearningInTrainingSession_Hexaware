package org.example.DAO;

import org.example.Entity.Employee;

import java.sql.SQLException;

public interface EmployeeDAO {
    boolean addEmployee(Employee employee) throws SQLException;
    boolean updateEmployee(Employee employee) throws SQLException;
    boolean removeEmployeeById(int id);
    Employee searchEmployeeById(int id);
    void displayAllEmployees();
}
