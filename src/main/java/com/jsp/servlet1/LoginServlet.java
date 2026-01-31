package com.jsp.servlet1;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.util.DBUtil;

@WebServlet("/loginhere")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get data from login form
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Connection con = null;

        try {
            // Get database connection
            con = DBUtil.getConnection();

            // SQL query
            String sql = "SELECT role FROM users3 WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            // If user exists
            if (rs.next()) {

                String role = rs.getString("role");

                if (role.equals("admin")) {
                    resp.sendRedirect("AdminDashboard.html");
                } 
                else {
                    resp.sendRedirect("UserDashboard.html");
                }

            } else {
                // Invalid login
                resp.sendRedirect("login.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
