
public interface Shape {
	double area();

	}
	class square implements Shape{
	   int  h;
	   
	   
	  public square() {
		  h=2;
		  
	   }
	   
		
		public double area() {
		   
			return h*h;
		}
		
	}
	class circle implements Shape{
		   int  r;
		   
		   
		  public circle() {
			  r=3;
			  
		   }
		   
			
			public double area() {
			   
				return 3.14*r*r;
			}
}