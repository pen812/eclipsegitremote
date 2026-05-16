
public class Human {
	 String name;
	  int age;
	  String sex;
	   public void showinfo(){
		System.out.println("name:"+name+"age:"+age+"sex:"+sex);
	  }
	   public Human(String name,int age, String sex) {
		   this.name="小米昂";
		   this.age=13;
		   this.sex="男";
	   }
	   public Human() {
		   String name="小米昂";
		   int age=13;
		   String sex="男";
	   }
	}
	  class Student extends Human{
		String id;
		public Student() {
		id="123";
		}
		public void showinfo(String id,String name,int age,String sex) {
			System.out.println("name:"+name+"age:"+age+"sex:"+sex);
			System.out.println("学生的信息："+id);
		}

}
