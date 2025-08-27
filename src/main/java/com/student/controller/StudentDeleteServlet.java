package com.student.controller;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteStudent")
public class StudentDeleteServlet extends HttpServlet {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/schooldb", "root", "vanix");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String rollParam = req.getParameter("rollNo");
        if (rollParam != null) {
            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM students WHERE roll_no = ?")) {
                ps.setInt(1, Integer.parseInt(rollParam));
                ps.executeUpdate();
            } catch (Exception e) {
                throw new ServletException(e);
            }
        }
        resp.sendRedirect("students");
    }
}
