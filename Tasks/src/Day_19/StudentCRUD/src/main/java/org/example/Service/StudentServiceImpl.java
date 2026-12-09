package org.example.Service;

import org.example.Entity.Student;
import org.example.Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService{
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "select * from student";
        try(Connection con = DBConnection.getConnection()){
            PreparedStatement prep = con.prepareStatement(sql);
            ResultSet rs = prep.executeQuery();
            while(rs.next()){
                Student st = new Student(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getInt(5),rs.getBoolean(6));
                students.add(st);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return students;
    }
}
