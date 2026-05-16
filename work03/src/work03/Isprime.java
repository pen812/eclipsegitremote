package work03;

import java.util.Scanner;

public class Isprime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scan=new Scanner(System.in);
		 System.out.println("输入一个整数");
	     int n=scan.nextInt();
	    int result= getb(n);
	}
	public static int getb(int n) {
		boolean b=true;
				for(int i=2;i<n;i++) {
			if((n%2)==0) {
				b=false;
			}
		}
		if(b) {
			System.out.println(n+"是素数");
		}else {
			System.out.println(n+"不是素数");}
		return n;
		}
	}


