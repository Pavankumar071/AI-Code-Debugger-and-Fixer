package dao;

import java.sql.*;

public class HistoryDAO {

    Connection con = DBConnection.getConnection();

    public void saveHistory(
            int userId,
            String original,
            String corrected
    ) {

        try {

            String q =
                    "insert into history(user_id,original_code,corrected_code) values(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setInt(1, userId);

            ps.setString(2, original);

            ps.setString(3, corrected);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}