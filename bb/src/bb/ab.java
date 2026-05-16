package bb;

public class ab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		String number="[0-9]{11}";
		String str2="12345678910";
		boolean result2=str2.matches(number);
		if(result2==true) { 
			System.out.println("OK");

		}else {
			 System.out.println("手机号不符合要求");
		}
		String add="^[a-zA-Z][a-zA-Z0-9]{0,9}$";
		String str3="a123456789";
		boolean result3=str3.matches(add);
		if(result3==true) { 
			System.out.println("OK");

		}else {
			 System.out.println("地址不符合要求");
		}
			}

	}


