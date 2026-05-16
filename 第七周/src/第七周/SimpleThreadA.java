package 第七周;

public class SimpleThreadA extends Thread{
private static int count=0;
public void run() {
	for(int i=1;i<1001;i++) {
		if(i%2!=0) {
			System.out.println(i); 
		}
 	}
}
	public static void main(String[] args) {
		Thread thread;
		thread=new SimpleThreadA();
		thread.start();
	}
}

