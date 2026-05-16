package a2;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPSender {

	public static void main(String[] args) throws Exception {
		// 定义一个指定端口号3333的发送端 DatagramSocket对象
		DatagramSocket client = new DatagramSocket(3333);
		// 定义要发送的数据数据
		//String str = "hello world";
		// 定义一个DatagramPacket数据报对象,封装发送端信息以及发送地址
		//DatagramPacket packet = new DatagramPacket(str.getBytes(), str.getBytes().length,
		//		InetAddress.getByName("localhost"), 1211);
		//System.out.println("开始发送信息....");
		BufferedReader bufin = new BufferedReader(new InputStreamReader(System.in));
		String str=null;
		while((str=bufin.readLine())!=null) {
			DatagramPacket packet = new DatagramPacket(str.getBytes(), str.getBytes().length,
						InetAddress.getByName("localhost"), 5690);
			client.send(packet);// 发送数据
		}
		
		client.close();

	}

}
