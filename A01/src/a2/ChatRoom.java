package a2;

import java.net.*;
import java.util.Scanner;

public class ChatRoom {

	public static void main(String[] args) throws SocketException {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("请输入聊天服务当前启动端口");
      int serverPort=sc.nextInt();
      System.out.println("请输入聊天服务发送信息对象的目标端口");
      int targetPort=sc.nextInt();
      System.out.println("初始化聊天系统");
      DatagramSocket socket=new DatagramSocket(serverPort);
      new Thread(new ChatReceiver(socket),"接收服务").start();
      new Thread(new ChatSend(socket,targetPort),"发送服务").start();
	}

}
