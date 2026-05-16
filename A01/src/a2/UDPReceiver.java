package a2;
import java.net.*;

public class UDPReceiver {

	public static void main(String[] args) throws Exception {
		// 定义一个指定端口号的接收端 DatagramSocket对象
		DatagramSocket server = new DatagramSocket(5690);
		// 定义一个字节数组用于接收数据
		byte[] buf = new byte[1024];
		// 定义一个DatagramPacket数据报对象用于封装接收的数据
		DatagramPacket packet = new DatagramPacket(buf, buf.length);
		System.out.println("等待接收数据....");
		while (true) {// 使用while循环不停地接收客户端发送的请求
			// 等待接收数据报数据，在没有接收到数据之前会处于阻塞状态
			server.receive(packet);
		//	System.out.println("xxx");
			// 调用DatagramPacket的方法获取接收到的信息，并转换为字符串形式
			String str = new String(packet.getData(), 0, packet.getLength());
			System.out.println(packet.getAddress() + ":" + packet.getPort() + "发送消息：" + str);
		}
		//server.close();//释放资源
	}

}
