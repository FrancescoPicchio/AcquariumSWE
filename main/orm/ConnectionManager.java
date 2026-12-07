package main.orm;
import java.sql.*;

public class ConnectionManager {

    private static final String url = "jdbc:postgresql://localhost:5432/aquarium";
    private static final String username = "admin";
    private static final String password = "password";
    private static Connection con = null;

    private ConnectionManager() {
    }

    static public Connection getConnection() throws SQLException, ClassNotFoundException {
        if (con == null)
            con = DriverManager.getConnection(url, username, password);
        return con;
    }

    //TODO delete once rest is fixed
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Connection conn = ConnectionManager.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM test");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.printf("id:%d name:%s surname:%s \n", rs.getInt("id"), rs.getString("name"),
                    rs.getString("surname"));
        }
    }
}
