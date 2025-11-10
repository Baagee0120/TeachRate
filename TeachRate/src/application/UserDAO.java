package application;

import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/sqldb";
    private static final String USER = "root";
    private static final String PASS = "1338151@Aa";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Register a new user – password is hashed with BCrypt */
    public boolean register(String username, String plainPassword) {
        String hashed = BCrypt.hashpw(plainPassword, BCrypt.gensalt());
        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashed);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if (e.getSQLState().equals("23000")) { // duplicate entry
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /** Authenticate user */
    public boolean login(String username, String plainPassword) {
        String sql = "SELECT password_hash FROM users WHERE username = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    return BCrypt.checkpw(plainPassword, storedHash);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}