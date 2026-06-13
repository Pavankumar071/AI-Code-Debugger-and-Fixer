
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dao.DBConnection;
import util.ApiClient;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DebugServlet")
public class DebugServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        PrintWriter out = response.getWriter();

        HttpSession session =
                request.getSession(false);

        if (session == null) {

            out.print("Login Required");
            return;
        }

        int userId =
                (int) session.getAttribute(
                        "userId"
                );

        // USER CODE
        String originalCode =
                request.getParameter("code");

        // AI DEBUGGING
        String correctedCode =
                ApiClient.debugCode(
                        originalCode
                );

        // SAVE HISTORY
        try {

            Connection con =
                    DBConnection.getConnection();

            String q =
            "insert into history(user_id, original_code, corrected_code) values(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setInt(1, userId);
            ps.setString(2, originalCode);
            ps.setString(3, correctedCode);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

        // SEND RESPONSE
        out.print(correctedCode);
    }
}

