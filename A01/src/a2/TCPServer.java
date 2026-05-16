package a2;
import java.io.*;
import java.net.*;


public class TCPServer {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       //创建指定端口号的服务端ServerSocket对象
		ServerSocket serverSocket=new ServerSocket(6011);
		while(true) {
			Socket client=serverSocket.accept();
			System.out.println("与客户端连接成功，开始进行数据交互");
			//获取客户端的输出流对象
			OutputStream os=client.getOutputStream();
			//当客户端连接到服务器时，向客户端输出数据
			os.write("你好，我是服务器".getBytes());
			//模拟与客户端交互耗时
			//Thread.sleep(5000);
			//System.out.println("结束与客户端的交互");
			//接收客户端的数据
			//得到接收数据的流
			InputStream is = client.getInputStream(); 
			//定义1024字节的缓冲区
			byte[] buf=new byte[1024];
			//将数据读出到缓冲区
			int len=is.read(buf);
			//输出缓冲区中的数据
			System.out.println(new String(buf,0,len));
			os.close();
			client.close();
		}
		
	}

}
