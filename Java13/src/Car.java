
public class Car {
	  private String brand;
	   private String color;
	   private double speed=0;
	   public Car(String brand,String color,double speed) {
		   this.brand=brand;
		   this.color=color;
		   this.speed=0;
	   }
	   public void setBrand(String brand) {
		   this.brand=brand;
	   }
	   public String getBrand() {
		   return brand;
	   }
	   public void setColor(String color) {
		   this.color=color;
	   }
	   public String getColor() {
		   return color;
	   }
	   public void setSpeed(double speed) {
		   this.speed=speed;
	   }
	   public double getSpeed() {
		   return speed;
	   }
	   
	}


