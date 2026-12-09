package org.example.Main;

import org.example.Entity.Student;
import org.example.Service.StudentServiceImpl;
import org.example.Util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    static void main() {
        StudentServiceImpl service = new StudentServiceImpl();
        try{
            con = DBConnection.getConnection();
            if(con!=null){
                System.out.println("Connection Done");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        boolean flag = true;
        while(flag){
            System.out.println("--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student By Id");
            System.out.println("4. Get Student By Id");
            System.out.println("5. Get All Students");
            System.out.println("6. Search Student By Name");
            System.out.println("7. Filter Student By Course");
            System.out.println("8. Exit");
            System.out.println("Enter Option : ");
            int opt = sc.nextInt();
            switch(opt){
                case 5:
                    List<Student> studentList = service.getAllStudents();
                    if(studentList!=null){
                        for (Student st:studentList){
                            System.out.println(st.toString());
                        }
                    }else{
                        System.out.println("No Student in the list");
                    }
                    break;
                case 8:
                    System.out.println("Exit from the program");
                    flag = false;
                    break;
            }

        }
    }
}
