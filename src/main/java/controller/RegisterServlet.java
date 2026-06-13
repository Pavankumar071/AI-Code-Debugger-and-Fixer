package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;

@WebServlet("/RegisterServlet")

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("user_name_xyz");
        String email = request.getParameter("user_email_xyz");
        String password = request.getParameter("user_password_xyz");

        User u = new User();

        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);

        UserDAO dao = new UserDAO();

        boolean status = dao.register(u);

        if(status) {

            response.sendRedirect("login.html");

        } else {

            response.getWriter().println("Registration Failed");
        }
    }
}