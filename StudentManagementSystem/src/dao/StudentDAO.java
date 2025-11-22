package dao;

import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private static final String URL  = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASS = "localhost"; // <-- change if needed

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student s) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES (?,?,?,?)");
        ps.setInt(1, s.getId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getCourse());
        ps.setString(4, s.getType());
        ps.executeUpdate();
        con.close();
    }

    public List<Student> getStudents() throws Exception {
        List<Student> list = new ArrayList<>();
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");
        while(rs.next()){
            list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getString("type")
            ));
        }
        con.close();
        return list;
    }

    public void updateStudent(Student s) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        PreparedStatement ps = con.prepareStatement("UPDATE students SET name=?,course=?,type=? WHERE id=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.setString(3, s.getType());
        ps.setInt(4, s.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?");
        ps.setInt(1,id);
        ps.executeUpdate();
        con.close();
    }

}
