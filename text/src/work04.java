import java.util.Scanner;

public class work04 {
public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("输入一个三位数：");
		int s = sc.nextInt();
		int a = s/100;
		int b = s/10%10;
		int c = s%10;
		if(s==a*a*a+b*b*b+c*c*c)
			System.out.println("true");
		else 
			System.out.println("false");
		

}
}
