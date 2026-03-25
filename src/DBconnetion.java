import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnetion {
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/btth_java3";
    private final static String USER = "root";
    private final static String PASSWORD = "12345789";

    public static Connection openConnection(){
        Connection con = null;
        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }
}