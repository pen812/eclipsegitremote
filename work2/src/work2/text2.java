package work2;

import java.util.Scanner;

public class text2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long n;
		Scanner sc = new Scanner(System.in);
		System.out.println("输入一个整数n");
		  n= sc.nextInt();
	        int i=1;
			int sum=1;
		while(i<=n){
			sum*=i;
			i=i+1;
			
		}
		
		System.out.println(sum);


	}

}
