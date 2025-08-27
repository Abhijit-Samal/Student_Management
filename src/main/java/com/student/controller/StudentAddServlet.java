package com.student.controller;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addStudent")
public class StudentAddServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/schooldb", "root", "vanix");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String cls = req.getParameter("studentClass");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "INSERT INTO students (name, class) VALUES (?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, cls);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.sendRedirect("students");
    }
}
