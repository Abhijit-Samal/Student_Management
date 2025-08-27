package com.student.controller;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.student.bean.Student;

@WebServlet("/editStudent")
public class StudentEditServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/schooldb", "root", "vanix");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String rollParam = req.getParameter("rollNo");
        if (rollParam == null) {
            resp.sendRedirect("students");
            return;
        }

        Student student = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT roll_no, name, `class` FROM students WHERE roll_no = ?")) {
            ps.setInt(1, Integer.parseInt(rollParam));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    student = new Student(
                        rs.getInt("roll_no"),
                        rs.getString("name"),
                        rs.getString("class")
                    );
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }

        req.setAttribute("student", student);
        req.getRequestDispatcher("edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String rollParam = req.getParameter("rollNo");
        String name = req.getParameter("name");
        String cls  = req.getParameter("studentClass");

        if (rollParam == null || name == null || cls == null) {
            resp.sendRedirect("students");
            return;
        }

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "UPDATE students SET name = ?, `class` = ? WHERE roll_no = ?")) {
            ps.setString(1, name);
            ps.setString(2, cls);
            ps.setInt(3, Integer.parseInt(rollParam));
            ps.executeUpdate();
        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("students");
    }
}
