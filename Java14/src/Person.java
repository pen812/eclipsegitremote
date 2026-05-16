
public class Person {
	
		   String id;
		   String name;
		   String job;
		   public Person(){
			   this.name="xxx";
			   this.id=id;
			   this.job=job;
		   }
		   public Person(String id,String name, String job) {
			   this.name=name;
			   this.id=id;
			   this.job=job;
		   }
		   public void Login() {
			   System.out.println(name+"登陆");
		   }
		   public void Register() {
			   System.out.println(name+"注册"); 
		   }
		   public void Talk() {
			   
			   System.out.println(name+"自我介绍"); 
		   } 
		}
		class Stchild extends Person{
			int money;
			public void text(){
				  System.out.println(name+"考试"); 
			}
			public void Talk() {
//				this.name="同学";
//				   this.id="123";
//				   this.job="学生";
//				   this.money=5000;
				   System.out.println("自我介绍: 编号："+id+",姓名："+name+",职位："+job+",学费："+money); 
			   }
		}
		class Teacher extends Person{
			double salary;
			public void work() {
				  System.out.println(name+"工作"); 
			}
			public void Talk() {
				this.name="老师";
				   this.id="123";
				   this.job="教师";
				   this.salary=5000;
				   System.out.println("自我介绍:编号："+id+",姓名："+name+",职位："+job+",工资："+salary); 
			   }
		}

