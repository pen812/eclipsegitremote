package a2;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class TCPClient {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		// 创建一个Socket并连接到给出地址和端口号的计算机
		Socket client = new Socket(InetAddress.getLocalHost(), 6003);
		// 给服务器端发送数据
		OutputStream os = client.getOutputStream();
		os.write("你好，我是客户端".getBytes());
		// 得到接收数据的流
		InputStream is = client.getInputStream();
		// 定义1024字节的缓冲区
		byte[] buf = new byte[1024];
		// 将数据读出到缓冲区
		int len = is.read(buf);
		// 输出缓冲区中的数据
		System.out.println(new String(buf, 0, len));
		is.close();
		client.close();
	}

}

