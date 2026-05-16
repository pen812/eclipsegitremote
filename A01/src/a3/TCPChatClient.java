package a3;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.swing.*;

public class TCPChatClient extends JFrame {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private JTextArea showArea;
    private JTextField inputField;
    private JButton sendBtn;

    public TCPChatClient() {
        initUI();
        new Thread(this::connectServer).start();
    }

    // 初始化界面
    private void initUI() {
        setTitle("TCP聊天客户端");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showArea = new JTextArea();
        showArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(showArea);

        inputField = new JTextField(20);
        sendBtn = new JButton("发送");

        JPanel panel = new JPanel();
        panel.add(inputField);
        panel.add(sendBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // 发送按钮事件
        sendBtn.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());
    }

    // 连接服务器
    private void connectServer() {
        try {
            socket = new Socket("127.0.0.1", 8888);
            showArea.append("已连接服务器\n");

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // 持续接收服务器消息
            String msg;
            while ((msg = in.readLine()) != null) {
                showArea.append("服务器：" + msg + "\n");
            }
        } catch (IOException e) {
            showArea.append("连接服务器失败：" + e.getMessage() + "\n");
        }
    }

    // 发送消息给服务器
    private void sendMessage() {
        String msg = inputField.getText().trim();
        if (!msg.isEmpty() && out != null) {
            out.println(msg);
            showArea.append("客户端：" + msg + "\n");
            inputField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TCPChatClient().setVisible(true));
    }
}
