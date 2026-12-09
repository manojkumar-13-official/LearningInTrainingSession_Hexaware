package org.example.Main;

import org.example.Connection.DBConnection;
import org.example.DAO.EmployeeDAOImp;
import org.example.Entity.Employee;
import org.example.Service.EmployeeService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main{
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    static void main() {
        EmployeeService employeeService = new EmployeeService(new EmployeeDAOImp());
        try{
            con = DBConnection.getConnection();
            if(con!=null){
                System.out.println("Connection Established");
            }
            boolean flag = true;
            while(flag){
                System.out.println("--- Employee Management ---");
                System.out.println("1. Add Employee");
                System.out.println("2. Update Employee");
                System.out.println("3. Remove Employee By Id");
                System.out.println("4. Search Employee");
                System.out.println("5. Display All Employees Records");
                System.out.println("6. Exit");
                System.out.println("Enter Option : ");
                int opt = sc.nextInt();
                switch(opt){
                    case 1:
                        System.out.println("Enter Employee Id : ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Employee Name : ");
                        String name = sc.nextLine();
                        System.out.println("Enter Employee Department : ");
                        String department = sc.nextLine();
                        System.out.println("Enter Employee Salary : ");
                        double salary = sc.nextDouble();
                        Employee emp = new Employee(id,name,department,salary);
                        System.out.println(employeeService.addEmployee(emp)?"Added":"Not Added");
                        break;
                    case 2:
                        break;
                    case 3:
                        System.out.println("Enter Employee Id to remove : ");
                        int removeId = sc.nextInt();
                        System.out.println(employeeService.removeEmployeeById(removeId)?"Removed Successfully":"Record is not present");
                        break;
                    case 4:
                        System.out.println("Enter Employee Id to search : ");
                        int searchId = sc.nextInt();
                        Employee empRes = employeeService.searchEmployeeById(searchId);
                        if(empRes!=null){
                            System.out.println(String.format("Id: %d | Name : %s | Department : %s | Salary : %.2f",empRes.getId(),empRes.getName(),empRes.getDepartment(),empRes.getSalary()));
                        }else{
                            System.out.println("No Employee Record");
                        }
                        break;
                    case 5:
                        employeeService.displayAllEmployees();
                        break;
                    case 6:
                        System.out.println("Exit the program");
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid Option");
                        flag = false;
                        break;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
