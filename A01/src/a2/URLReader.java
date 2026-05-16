package a2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class URLReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			URL url = new URL("https://news.hnzj.edu.cn/info/1011/17557.htm");
			// 通过URL的openStream方法获取URL对象所表示的资源的字节输入流
			InputStream is = url.openStream();
			// 将字节流转换为字符输入流
			InputStreamReader isr = new InputStreamReader(is, "utf-8");
			// 为字符输入流添加缓冲
			BufferedReader br = new BufferedReader(isr);
			String str;
			while ((str = br.readLine()) != null) {
				System.out.println(str);
			}
			br.close();
			isr.close();
			is.close();

		//} 
		//catch (MalformedURLException e) {
			//e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
