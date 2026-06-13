package controller;

import java.io.IOException;
import java.io.PrintWriter;

import dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;

@WebServlet("/ProfileServlet")

public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        HttpSession session =
                request.getSession(false);

        if(session == null) {

            response.sendRedirect(
                    "login.html"
            );

            return;
        }

        int userId =
                (int) session.getAttribute(
                        "userId"
                );

        UserDAO dao =
                new UserDAO();

        User u =
                dao.getUserById(userId);

        out.println("""

        <!DOCTYPE html>

        <html>

        <head>

        <meta charset='UTF-8'>

        <title>Profile</title>

        <!-- Bootstrap -->

        <link href=
        'https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css'
        rel='stylesheet'>

        <!-- Bootstrap Icons -->

        <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <style>

        body {

            overflow-x: hidden;
            background-color: #f4f6f9;
        }

        /* Sidebar */

        .sidebar {

            width: 250px;
            height: 100vh;
            background: #212529;
            position: fixed;
            padding-top: 20px;
        }

        .sidebar h3 {

            color: white;
            text-align: center;
            margin-bottom: 30px;
        }

        .sidebar a {

            display: block;
            color: white;
            padding: 15px 25px;
            text-decoration: none;
            transition: 0.3s;
        }

        .sidebar a:hover {

            background: #0d6efd;
        }

        /* Main Content */

        .main-content {

            margin-left: 250px;
            padding: 20px;
        }

        /* Navbar */

        .custom-navbar {

            background: white;
            padding: 15px 20px;
            border-radius: 10px;
            box-shadow:
            0px 2px 10px rgba(0,0,0,0.1);
            margin-bottom: 20px;
        }

        /* Profile Card */

        .profile-card {

            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow:
            0px 2px 10px rgba(0,0,0,0.1);
        }

        .profile-icon {

            font-size: 80px;
            color: #0d6efd;
        }

        </style>

        </head>

        <body>

        <!-- Sidebar -->

        <div class="sidebar">

            <h3>

            AI Debugger

            </h3>

            <a href="ProfileServlet">

            <i class="bi bi-person-circle"></i>

            Profile

            </a>

            <a href="HistoryServlet">

            <i class="bi bi-clock-history"></i>

            History

            </a>

            <a href="dashboard.html">

            <i class="bi bi-house-fill"></i>

            Home

            </a>

            <a href="LogoutServlet">

            <i class="bi bi-box-arrow-right"></i>

            Logout

            </a>

        </div>

        <!-- Main Content -->

        <div class="main-content">

            <!-- Navbar -->

            <div class="custom-navbar d-flex
            justify-content-between align-items-center">

                <h4>

                <i class="bi bi-person-circle text-primary"></i>

                Profile

                </h4>

            </div>

            <!-- Profile Card -->

            <div class="profile-card text-center">

                <div class="profile-icon mb-3">

                <i class="bi bi-person-circle"></i>

                </div>

                <h3 class="mb-4">

                Welcome,
        """ + u.getName() + """
                </h3>

                <hr>

                <div class="text-start mt-4">

                    <p class="fs-5">

                    <b>User ID :</b>
        """ + u.getId() + """
                    </p>

                    <p class="fs-5">

                    <b>Full Name :</b>
        """ + u.getName() + """
                    </p>

                    <p class="fs-5">

                    <b>Email :</b>
        """ + u.getEmail() + """
                    </p>

                </div>

            </div>

        </div>

        </body>

        </html>

        """);
    }
}