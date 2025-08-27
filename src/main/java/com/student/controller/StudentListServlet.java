package com.student.controller;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.student.bean.Student;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/schooldb", "root", "vanix");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Student> students = new ArrayList<>();
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                students.add(new Student(
                    rs.getInt("roll_no"),
                    rs.getString("name"),
                    rs.getString("class")
                ));
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.setAttribute("students", students);
        req.getRequestDispatcher("list.jsp").forward(req, resp);
    }
}
