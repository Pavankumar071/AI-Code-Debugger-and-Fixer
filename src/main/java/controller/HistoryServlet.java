package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/HistoryServlet")

public class HistoryServlet extends HttpServlet {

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

        out.println("""

        <!DOCTYPE html>

        <html>

        <head>

        <meta charset='UTF-8'>

        <title>History</title>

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

        /* Main */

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

        /* History Card */

        .history-card {

            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow:
            0px 2px 10px rgba(0,0,0,0.1);
        }

        textarea {

            resize: none;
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

                <i class="bi bi-clock-history text-primary"></i>

                Debug History

                </h4>

                

            </div>

            <!-- History Card -->

            <div class="history-card">

            <h3 class="mb-4">

            Your Debug History

            </h3>

        """);

        try {

            Connection con =
                    DBConnection.getConnection();

            String q =
            "select * from history where user_id=? order by id desc";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                out.println("""

                <div class='card mb-4 shadow-sm'>

                    <div class='card-body'>

                       
                        <label>

                        <b>Original Code:</b>

                        </label>

                        <textarea
                        class='form-control mb-3'
                        rows='8'>
                """ + rs.getString("original_code") + """
                        </textarea>

                        <label>

                        <b>Corrected Code:</b>

                        </label>

                        <textarea
                        class='form-control mb-3'
                        rows='8'>
                """ + rs.getString("corrected_code") + """
                        </textarea>

                    </div>

                </div>

                """);
            }

        } catch(Exception e) {

            e.printStackTrace();

            out.println("""

            <div class='alert alert-danger'>

            Failed to load history.

            </div>

            """);
        }

        out.println("""

            </div>

        </div>

        </body>

        </html>

        """);
    }
}