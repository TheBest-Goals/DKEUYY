import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgresDB implements IDB {
    private static PostgresDB instance;
    private Connection connection;

    public PostgresDB() {}

    public static PostgresDB getInstance() {
        if (instance == null) {
            instance = new PostgresDB();
        }
        return instance;
    }

    @Override
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String host = "localhost";
            String database = "muson_db";
            String user = "postgres";
            String pass = "2019";
            String url = "jdbc:postgresql://" + host + ":5432/" + database;
            connection = DriverManager.getConnection(url, user, pass);
        }
        return connection;
    }
}

class PostgresDBFactory {
    public static PostgresDB create() {
        return PostgresDB.getInstance();
    }
}