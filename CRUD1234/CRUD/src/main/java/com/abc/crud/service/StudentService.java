/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.abc.crud.service;

import com.abc.crud.entity.Student;
import com.abc.crud.repository.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author B-9
 */
public class StudentService {
    public void addStudent(Student stu){
        String insertSQL = "INSERT INTO student (name, email, age, dob) VALUES(?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(insertSQL);) {
            ps.setString(1, stu.getName());
            ps.setString(2, stu.getEmail());
            ps.setInt(3, stu.getAge());
            ps.setDate(4, Date.valueOf(stu.getDob()));
            ps.executeUpdate();
            System.out.println("Student added successfully!!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Student> getAllStudent(){
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
//             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery();) {
            
            while(rs.next()){
                Student stu = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getDate("dob").toLocalDate()
                );
                students.add(stu);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students; 
    }
    
    public Student getById(int id){
        Student stu = null;
        String sql = "SELECT * FROM student WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    stu = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getDate("dob").toLocalDate()
                    );
                }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stu;
    }
    
    public void updateStudent(Student stu){
        String sql = "UPDATE student SET name = ?, email = ?, age = ?, dob = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, stu.getName());
            ps.setString(2, stu.getEmail());
            ps.setInt(3, stu.getAge());
            ps.setDate(4, Date.valueOf(stu.getDob()));
            ps.setInt(5, stu.getId());
            ps.executeUpdate();
            System.out.println("Student's data is updated successfully!!");
        } catch (Exception e) {
            e.printStackTrace();
        }  
    }
    
    public void deleteStudent(int id){
        String sql = "DELETE FROM student WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int val = ps.executeUpdate();
            if(val < 1){
                System.out.println("Id is not exists.");
            }else{
                System.out.println("deleted successfully!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public void deleteStudents(List<Integer> idList){
        if(idList == null || idList.isEmpty()){
            System.out.println("No IDs provided to delete.");
            return;
        }
        String ids = "";
        for(int i = 0; i < idList.size(); i++){
            ids += idList.get(i);
            if(i != idList.size()-1){
                ids += ",";
            }
        }
        String sql = "DELETE FROM student WHERE id IN (" + ids + ")";
         try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            int val = ps.executeUpdate();
            System.out.println(val + " students are deleted successfully!!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}
