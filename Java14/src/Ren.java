
public class Ren {
     String name;
     int age;
     String sex;
     public  Ren() {
    	
     }
     public Ren(String name,int age, String sex) {
    	 this.name=name;
    	 this.age=age;
    	 this.sex=sex;
     }
     public void showlnfo() {
    	System.out.println("姓名"+name+",年龄"+age+",性别"+sex); 
     }
     
}
 class xuesheng extends Ren{
	String id;
	public xuesheng(){
		super();
	}
	public xuesheng(String name,int age, String sex,String id) {
		super();
		this.id=id;
	}
	 public void showlnfo() {
	    	System.out.println("姓名"+name+",年龄"+age+",性别"+sex+",学号"+id); 
	     }
}