package a2;

import java.net.InetAddress;


public class Example_InetAddress {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//获取本地主机InetAddress对象
      InetAddress localAdd=InetAddress.getLocalHost();
      //获取主机名为“www.hnzj.edu.cn”的InetAddress对象
      InetAddress remoteAdd=InetAddress.getByName("www.hnzj.edu.cn");
      System.out.println("本机的IP地址："+localAdd.getHostAddress());
      System.out.println("hnzj的IP地址"+remoteAdd.getHostAddress());
      System.out.println("3秒内是否可以访问："+remoteAdd.isReachable(3000));
      System.out.println("hnzj的主机名为："+remoteAdd.getHostName());
	}

}
