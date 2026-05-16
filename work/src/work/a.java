package work;
import java.util.Scanner;

public class a {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in); 
		System.out.println("第一个数");
		int num1=sc.nextInt();
		System.out.println("第二个数");
		int num2=sc.nextInt();
		System.out.println("第三个数");
		int num3=sc.nextInt();
		if(num1<num2){
			if(num1>num3) {
				System.out.println(num3+"<"+num1+"<"+num2);
				}
			else if(num2<num3) {
				System.out.println(num1+"<"+num2+"<"+num3);
				}
			else {
				System.out.println(num1+"<"+num3+"<"+num2);
				}
	}
		else if(num2>num1){
			if(num2>num3) {
				System.out.println(num3+"<"+num2+"<"+num1);
				}
			else if(num1<num3) {
				System.out.println(num2+"<"+num1+"<"+num3);
				}
			else {
				System.out.println(num2+"<"+num3+"<"+num1);
				}
		}
}
}

	


