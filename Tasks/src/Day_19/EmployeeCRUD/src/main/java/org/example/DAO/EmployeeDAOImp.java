package org.example.DAO;

import org.example.Connection.DBConnection;
import org.example.Entity.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAOImp implements EmployeeDAO{
    @Override
    public boolean addEmployee(Employee employee) throws SQLException {
        String sql = "insert into employee values (?,?,?,?)";
        try(Connection con = DBConnection.getConnection();PreparedStatement prep = con.prepareStatement(sql)){
            prep.setInt(1,employee.getId());
            prep.setString(2, employee.getName());
            prep.setString(3, employee.getDepartment());
            prep.setDouble(4,employee.getSalary());
            int f = prep.executeUpdate();
            if(f==1) return true;
        }
        return false;
    }

    @Override
    public boolean updateEmployee(Employee employee) throws SQLException {
        return false;
    }

    @Override
    public boolean removeEmployeeById(int id) {
        String sql = "delete from employee where id = ?";
        try(Connection con = DBConnection.getConnection();PreparedStatement prep = con.prepareStatement(sql)){
            prep.setInt(1,id);
            int f = prep.executeUpdate();
            if(f==1) return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public Employee searchEmployeeById(int id) {
        String sql = "select * from employee where id =?";
        try(Connection con = DBConnection.getConnection()){
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setInt(1,id);
            ResultSet rs = prep.executeQuery();
            while(rs.next()){
                return new Employee(rs.getInt("id"),rs.getString("name"),rs.getString("department"),rs.getDouble("salary"));
            }
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void displayAllEmployees() {
        String sql = "select * from Employee";
        try(Connection con = DBConnection.getConnection();PreparedStatement prep = con.prepareStatement(sql)){
            ResultSet rs = prep.executeQuery();
            while(rs.next()){
                System.out.println(String.format("Id: %d | Name : %s | Department : %s | Salary : %.2f",rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
