package Z;
import javax.swing.*;
import java.awt.*;

public class TestSwing extends JFrame {
    public TestSwing() {
        setTitle("测试窗口");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // 添加按钮和标签
        JPanel panel = new JPanel();
        panel.add(new JLabel("测试组件"));
        panel.add(new JButton("测试按钮"));
        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestSwing().setVisible(true));
    }
}
