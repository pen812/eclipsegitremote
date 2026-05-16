package 第七周;

public class SimpleThread extends Thread {
    private static int count=0;
    private int id;
    public SimpleThread() {
  	  super();
  	  count++;
  	  id=count;
    }
    public void run() {
  	  for(int i=1;i<10;i++) {
  		  System.out.println("thread"+id+":i="+i);
  	  }
    }
    public static void main(String[] args) {
  	  Thread thread1;
  	  Thread thread2;
  	  Thread thread3;
  	  thread1=new SimpleThread();
  	  thread2=new SimpleThread();
  	  thread3=new SimpleThread();
  	  thread1.start();
  	  thread2.start();
  	  thread3.start();
    }
}
