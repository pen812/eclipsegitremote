interface vipprice{
	double discount=0.85;
	void reducedprice();
	
}

public class Goods {
   double unitprice;
   int account;
   public Goods(double unitprice,int account) {
	   this.unitprice=unitprice;
	   this.account=account;
	   
   }
   
}
 class  clothing extends Goods implements vipprice{
   String style;
   
	
	public clothing(double unitprice, int account,String style) {
		super(unitprice, account);
		this.style=style;
		
	}

	public void reducedprice() {
	  System.out.println("价格为"+unitprice*0.85*account);
	  
		
	}
	public String tostring() {
		return "单价"+unitprice   +",数量"+ account  +",类型为"+style;
		
	}
	 
 }
