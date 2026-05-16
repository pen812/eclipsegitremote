package worka;

public class textStaff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Manager m=new Manager();
m.setName("计算机经理");
m.setNumber("003");
System.out.println("姓名"+m.getName()+"编号"+m.getNumber()+"工资"+m.getSalary(17, 2));
	}
Accountant a=new Accountant();


}