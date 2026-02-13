import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    //jdbc:sqlite:file_path (will create file if not exist)
    private static final String URI = "jdbc:sqlite:SkiShop4.db";

    private static Connection connection;

    public static Connection getConnection() throws SQLException {

        //only create new connection if not already exists
        if(connection == null || connection.isClosed()){
            connection = DriverManager.getConnection(URI);
        }
        return connection;
    }

    public static void closeConnection() throws SQLException {
        connection.close();
    }
}