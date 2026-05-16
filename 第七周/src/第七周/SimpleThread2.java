package 第七周;

public class SimpleThread2 implements Runnable{
	private static int count=0;
	private int id;
	public SimpleThread2() {
		super();
		count++;
		id=count;
	}
public void run() {
	for(int i=0;i<10;i++) {
		System.out.println("thread"+id+":i="+i);
	}
}
public static void main(String[] args) {
	  Thread thread1;
	  Thread thread2;
	  Thread thread3;
	  thread1=new  Thread(new SimpleThread2());
	  thread2=new  Thread(new SimpleThread2());
	  thread3=new  Thread(new SimpleThread2());
	  thread1.start();
	  thread2.start();
	  thread3.start();
}
}
