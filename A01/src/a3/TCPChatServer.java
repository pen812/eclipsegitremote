package a3;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.swing.*;

public class TCPChatServer extends JFrame {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private JTextArea showArea;
    private JTextField inputField;
    private JButton sendBtn;

    public TCPChatServer() {
        initUI();
        new Thread(this::startServer).start();
    }

    // 初始化界面
    private void initUI() {
        setTitle("TCP聊天服务器");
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

    // 启动服务器
    private void startServer() {
        try {
            serverSocket = new ServerSocket(8888);
            showArea.append("服务器已启动，等待客户端连接...\n");
            clientSocket = serverSocket.accept();
            showArea.append("客户端已连接：" + clientSocket.getInetAddress() + "\n");

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            // 持续接收客户端消息
            String msg;
            while ((msg = in.readLine()) != null) {
                showArea.append("客户端：" + msg + "\n");
            }
        } catch (IOException e) {
            showArea.append("服务器异常：" + e.getMessage() + "\n");
        }
    }

    // 发送消息给客户端
    private void sendMessage() {
        String msg = inputField.getText().trim();
        if (!msg.isEmpty() && out != null) {
            out.println(msg);
            showArea.append("服务器：" + msg + "\n");
            inputField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TCPChatServer().setVisible(true));
    }
}