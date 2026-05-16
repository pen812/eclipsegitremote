package Z;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// 实现 BaseDao 接口，指定泛型为 User（针对 user 表操作）
public class UserDaoImpl implements BaseDao<User> {

    // 1. 新增用户
    @Override
    public int add(User user) {
        String sql = "INSERT INTO user(name, age) VALUES (?, ?)"; // SQL 插入语句（? 为占位符，防止 SQL 注入）
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection(); // 获取连接
            ps = conn.prepareStatement(sql); // 预处理 SQL
            ps.setString(1, user.getName()); // 给占位符赋值（第1个?=用户名）
            ps.setInt(2, user.getAge());    // 给占位符赋值（第2个?=年龄）
            return ps.executeUpdate();      // 执行更新，返回影响行数
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("新增用户失败！");
        } finally {
            JDBCUtil.close(conn, ps, null); // 释放资源（无 ResultSet，传 null）
        }
        return 0; // 失败返回 0
    }

    // 2. 根据 ID 删除用户
    @Override
    public int delete(Integer id) {
        String sql = "DELETE FROM user WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id); // 占位符赋值（第1个?=用户ID）
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("删除用户失败！");
        } finally {
            JDBCUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 3. 修改用户信息
    @Override
    public int update(User user) {
        String sql = "UPDATE user SET name=?, age=? WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName()); // 第1个?=新用户名
            ps.setInt(2, user.getAge());    // 第2个?=新年龄
            ps.setInt(3, user.getId());     // 第3个?=用户ID（指定修改哪条数据）
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("修改用户失败！");
        } finally {
            JDBCUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 4. 根据 ID 查询单个用户
    @Override
    public User getById(Integer id) {
        String sql = "SELECT * FROM user WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery(); // 执行查询，返回结果集
            if (rs.next()) { // 若查询到数据，封装为 User 对象
                return new User(
                    rs.getInt("id"),    // 从结果集获取 id
                    rs.getString("name"),// 从结果集获取 name
                    rs.getInt("age")     // 从结果集获取 age
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("查询用户失败！");
        } finally {
            JDBCUtil.close(conn, ps, rs); // 释放结果集资源
        }
        return null; // 未查询到返回 null
    }

    // 5. 查询所有用户
    @Override
    public List<User> listAll() {
        String sql = "SELECT * FROM user";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<User> userList = new ArrayList<>(); // 存储所有用户的列表
        try {
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) { // 循环读取结果集，封装为 User 对象添加到列表
                userList.add(new User(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("查询所有用户失败！");
        } finally {
            JDBCUtil.close(conn, ps, rs);
        }
        return userList; // 返回用户列表
    }
}