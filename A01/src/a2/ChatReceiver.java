package a2;

import java.io.IOException;
import java.net.*;

public class ChatReceiver implements Runnable {
	//聊天程序收发平台DatagramSocket对象
	private DatagramSocket server;
	
   /**
	 * @param server
	 */
	public ChatReceiver(DatagramSocket server) {
		super();
		this.server = server;
	}

public void run() {
	   byte[] buf=new byte[1024];
	   DatagramPacket packet=new DatagramPacket(buf,buf.length);
	   while(true) {
		   try {
			server.receive(packet);
			//显示聊天信息
			String str=new String(packet.getData(),0,packet.getLength());
			System.out.println("收到"+packet.getAddress()+":"+packet.getPort()+str);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
	   }
   }
}
