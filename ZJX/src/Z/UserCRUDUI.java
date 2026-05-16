package Z;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UserCRUDUI extends JFrame {
    // 依赖Dao层
    private BaseDao<User> userDao = new UserDaoImpl();
    // 界面组件
    private JTextField tfId, tfName, tfAge;
    private JTable table;
    private DefaultTableModel tableModel;

    public UserCRUDUI() {
        // 窗口基础配置
        setTitle("用户管理系统（CRUD可视化）");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // 1. 输入区域
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("用户信息"));
        inputPanel.add(new JLabel("用户ID："));
        tfId = new JTextField(15);
        inputPanel.add(tfId);
        inputPanel.add(new JLabel("姓名："));
        tfName = new JTextField(15);
        inputPanel.add(tfName);
        inputPanel.add(new JLabel("年龄："));
        tfAge = new JTextField(15);
        inputPanel.add(tfAge);
        add(inputPanel);

        // 2. 按钮区域
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnAdd = new JButton("新增");
        JButton btnUpdate = new JButton("修改");
        JButton btnDelete = new JButton("删除");
        JButton btnQuery = new JButton("查询所有");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnQuery);
        add(btnPanel);

        // 3. 表格区域
        tableModel = new DefaultTableModel(new String[]{"用户ID", "姓名", "年龄"}, 0);
        table = new JTable(tableModel);
        table.setPreferredScrollableViewportSize(new Dimension(550, 150));
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        // 4. 按钮事件
        // 新增
        btnAdd.addActionListener(e -> {
            try {
                String name = tfName.getText().trim();
                int age = Integer.parseInt(tfAge.getText().trim());
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "姓名不能为空！");
                    return;
                }
                int result = userDao.add(new User(null, name, age));
                JOptionPane.showMessageDialog(null, result > 0 ? "新增成功" : "新增失败");
                clearInput();
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "年龄请输入整数！");
            }
        });

        // 修改
        btnUpdate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfId.getText().trim());
                String name = tfName.getText().trim();
                int age = Integer.parseInt(tfAge.getText().trim());
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "姓名不能为空！");
                    return;
                }
                int result = userDao.update(new User(id, name, age));
                JOptionPane.showMessageDialog(null, result > 0 ? "修改成功" : "修改失败");
                clearInput();
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID/年龄请输入整数！");
            }
        });

        // 删除
        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfId.getText().trim());
                int confirm = JOptionPane.showConfirmDialog(null, "确定删除吗？", "确认", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int result = userDao.delete(id);
                    JOptionPane.showMessageDialog(null, result > 0 ? "删除成功" : "删除失败");
                    clearInput();
                    refreshTable();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "ID请输入整数！");
            }
        });

        // 查询所有
        btnQuery.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    // 清空输入框
    private void clearInput() {
        tfId.setText("");
        tfName.setText("");
        tfAge.setText("");
    }

    // 刷新表格
    private void refreshTable() {
        List<User> userList = userDao.listAll();
        tableModel.setRowCount(0);
        for (User user : userList) {
            tableModel.addRow(new Object[]{user.getId(), user.getName(), user.getAge()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UserCRUDUI::new);
    }
}