package work2;

import java.util.Scanner;

public class text4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner scanner=new Scanner(System.in);
     System.out.println("请输入下线限");
     int min=scanner.nextInt();
     System.out.println("请输入上线限");
     int max=scanner.nextInt();
     boolean b;
     for( ;min<=max;min++) {
    	 b=true;
    	 for(int i=2;i<min;i++) {
    		if(min%i==0) 
    		 b=false;
    	 }
    	 if(b)
    		 System.out.println(min+"是素数");
     }
	}

}
