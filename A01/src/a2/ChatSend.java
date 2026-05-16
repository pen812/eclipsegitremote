package a2;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;
public class ChatSend implements Runnable{
	//聊天程序收发平台DatagramSocket对象
		private DatagramSocket client;
		//聊天程序所在端口号
		private int targetPort;
		/**
		 * @param client
		 * @param targetPort
		 */
		public ChatSend(DatagramSocket client, int targetPort) {
			super();
			this.client = client;
			this.targetPort = targetPort;
		}
		public void run() {
			//输入并获取键盘要发送的聊天信息
			Scanner sc=new Scanner(System.in);
			while(true) {
				String data=sc.nextLine();
				//封装数据到DatagramPacket数据包发送对象中
				byte[] buf=data.getBytes();
				DatagramPacket packet;
				try {
					packet = new DatagramPacket(buf,buf.length,InetAddress.getByName("127.0.0.1"),targetPort);
					client.send(packet);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

}
}
