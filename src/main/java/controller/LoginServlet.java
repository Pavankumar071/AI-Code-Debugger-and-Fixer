package controller;

import java.io.IOException;

import java.sql.*;

import dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("user_email_xyz");

        String password = request.getParameter("user_password_xyz");

        try {

            Connection con = DBConnection.getConnection();

            String q = "select * from users where email=? and password=?";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, email);

            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                HttpSession session = request.getSession();

                session.setAttribute("userId", rs.getInt("id"));

                response.sendRedirect("dashboard.html");

            } else {

                response.getWriter().println("Invalid Credentials");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Forward the work to your existing post method, or handle it here
        doPost(request, response); 
    }
}