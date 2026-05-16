package a2;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ThreadTCPServer {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		// 创建指定端口号为6001的服务端ServerSocket对象
		ServerSocket serverSocket = new ServerSocket(6003);
		while (true) {
			Socket client = serverSocket.accept();
			// 针对每一个客户端请求创建一个线程进行连接管理
			new Thread() {
				public void run() {
					try {
						// 获取当前连接的客户端所在的端口号
						int port = client.getPort();						
						System.out.println("与端口号为" + port + "的客户端连接成功");
						//得到接收数据的流
						InputStream is = client.getInputStream(); 
						//定义1024字节的缓冲区
						byte[] buf=new byte[1024];
						//将数据读出到缓冲区
						int len=is.read(buf);
						//输出缓冲区中的数据
						System.out.println(new String(buf,0,len));
						// 获取客户端的输出流对象
						OutputStream os = client.getOutputStream();
						// 当客户端连接到服务器时，向客户端输出数据
						os.write("你好，我是服务器".getBytes());
						// 模拟与客户端交互耗时
						Thread.sleep(5000);
						System.out.println("结束与客户端的交互");
						os.close();
						client.close();
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

			}.start();

		}
	}
}
