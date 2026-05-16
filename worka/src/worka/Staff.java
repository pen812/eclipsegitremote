package worka;

public class Staff {
   private String name;
   private String number;
   public void setNumber(String number) {
	   this.number=number;
   }
   public String getNumber() {
	   return number;
   }
   public void setName(String name) {
	   this.name=name;
   }
   public String getName() {
	   return name;
   }
}
class Manager extends Staff{
	double salary;
	double getSalary(int workday,int notworeday) {
		salary=3000+workday*100-notworeday*200;
		return salary;
	}
	
}
class Accountant extends Staff{
	double salary;
	double getSalary(int workday,int notworeday) {
		salary=2800+workday*100-notworeday*200;
		return salary;
	}
	
}