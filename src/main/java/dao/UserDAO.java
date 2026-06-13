package dao;

import java.sql.*;
import model.User;

public class UserDAO {

    Connection con = DBConnection.getConnection();

    public boolean register(User u) {

        try {

            String q = "insert into users(name,email,password) values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());

            int i = ps.executeUpdate();

            if(i > 0) {
                return true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    
    public User getUserById(int id) {

        User u = null;

        try {

            String q =
            "select * from users where id=?";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                u = new User();

                u.setId(rs.getInt("id"));

                u.setName(rs.getString("name"));

                u.setEmail(rs.getString("email"));

                u.setPassword(rs.getString("password"));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return u;
    }
}