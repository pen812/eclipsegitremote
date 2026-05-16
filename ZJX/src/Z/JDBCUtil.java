package Z;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCUtil {
    // 数据库连接参数（需与自己的 MySQL 配置匹配）
    private static final String URL = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // 你的 MySQL 用户名（默认 root）
    private static final String PASSWORD = "123456";   // 你的 MySQL 密码（安装时设置）

    // 静态代码块：加载 MySQL 驱动（MySQL 8.0+ 可省略，但保留更兼容）
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("MySQL 驱动加载失败！");
        }
    }

    //  获取数据库连接（返回 Connection 对象，供后续操作）
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 释放资源（Connection/PreparedStatement/ResultSet 必须关闭，避免内存泄漏）
    public static void close(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();   // 关闭结果集
            if (ps != null) ps.close();   // 关闭预处理语句
            if (conn != null) conn.close();// 关闭连接
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("资源释放失败！");
        }
    }
}