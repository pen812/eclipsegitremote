package work;
import java.util.Scanner;

public class text01 {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("输入一个三位数：");
		int s = sc.nextInt();
		int a = s/100;
		int b = s/10%10;
		int c = s%10;
		int d = a+b+c;
		System.out.println("百位数"+a);
		System.out.println("十位数"+b);
		System.out.println("个位数"+c);		
		System.out.println("三个数字之和"+d);
		
		
		
		
		
	}

}
