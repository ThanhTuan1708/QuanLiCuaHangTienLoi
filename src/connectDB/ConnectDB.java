package connectDB;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Quản lý một kết nối dùng chung tới SQL Server.
 *
 * Lưu ý cho các DAO: KHÔNG đóng Connection lấy từ {@link #getConnection()}
 * (không đặt nó trong try-with-resources). Chỉ đóng Statement/ResultSet.
 * Kết nối được đóng một lần khi thoát ứng dụng qua {@link #disconnect()}.
 *
 * Thông tin kết nối đọc theo thứ tự ưu tiên:
 *   1. System property: -Ddb.url=... -Ddb.user=... -Ddb.password=...
 *   2. File db.properties trong thư mục chạy chương trình (thư mục project)
 *   3. Giá trị mặc định bên dưới
 */
public class ConnectDB {
    private static final String DEFAULT_URL = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyCuaHangTienLoi";
    private static final String DEFAULT_USER = "sa";
    private static final String DEFAULT_PASSWORD = "sapassword";

    private static final ConnectDB instance = new ConnectDB();
    private static Connection con = null;

    private final String url;
    private final String user;
    private final String password;

    private ConnectDB() {
        Properties fileProps = loadPropertiesFile();
        url = read("db.url", fileProps, DEFAULT_URL);
        user = read("db.user", fileProps, DEFAULT_USER);
        password = read("db.password", fileProps, DEFAULT_PASSWORD);
    }

    public static ConnectDB getInstance() {
        return instance;
    }

    public static synchronized Connection getConnection() throws SQLException {
        if (con == null || con.isClosed()) {
            instance.connect();
        }
        return con;
    }

    public synchronized void connect() throws SQLException {
        if (con != null && !con.isClosed()) {
            return;
        }
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Không tìm thấy driver JDBC: " + e.getMessage(), e);
        }
        con = DriverManager.getConnection(url, user, password);
    }

    public synchronized void disconnect() {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                con = null;
            }
        }
    }

    private static Properties loadPropertiesFile() {
        Properties props = new Properties();
        Path path = Paths.get("db.properties");
        if (Files.isRegularFile(path)) {
            try (InputStream in = new FileInputStream(path.toFile())) {
                props.load(in);
            } catch (IOException e) {
                System.err.println("Không đọc được db.properties: " + e.getMessage());
            }
        }
        return props;
    }

    private static String read(String key, Properties fileProps, String defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = fileProps.getProperty(key);
        }
        return (value == null || value.trim().isEmpty()) ? defaultValue : value.trim();
    }
}
