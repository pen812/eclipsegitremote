package a4;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookStockChart extends JFrame {
    // 数据库连接信息
    private static final String URL = "jdbc:mysql://localhost:3306/你的数据库名?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PWD = "你的数据库密码";

    public BookStockChart(String title) {
        super(title);
        // 获取数据集
        DefaultCategoryDataset dataset = getBookStockData();
        // 创建柱状图
        JFreeChart chart = ChartFactory.createBarChart(
                "图书库存统计", // 图表标题
                "出版社",      // 横轴标签
                "库存量（本）", // 纵轴标签
                dataset,        // 数据集
                PlotOrientation.VERTICAL, // 图表方向
                false,          // 是否显示图例
                true,           // 是否显示工具提示
                false           // 是否生成URL链接
        );
        // 创建图表面板并添加到窗口
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
        setContentPane(chartPanel);
    }

    // 从数据库查询数据并构建数据集
    private DefaultCategoryDataset getBookStockData() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // 加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 建立连接
            conn = DriverManager.getConnection(URL, USER, PWD);
            // 编写查询SQL：按出版社分组统计库存
            String sql = "SELECT publisher, SUM(stock) AS total_stock FROM bookinfo GROUP BY publisher";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            // 遍历结果集，填充数据集
            while (rs.next()) {
                String publisher = rs.getString("publisher");
                int stock = rs.getInt("total_stock");
                dataset.addValue(stock, "库存量", publisher);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dataset;
    }

    // 主方法运行程序
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BookStockChart frame = new BookStockChart("图书库存统计");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null); // 窗口居中
            frame.setVisible(true);
        });
    }
}