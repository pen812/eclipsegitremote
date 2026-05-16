
public abstract class Card {
     private String name;
     private double balance;
     private String pay;
    public void name() {
    	 System.out.println("主人姓名"+name);
     }
    
    public void balance() {
   	 System.out.println("余额"+balance);
    }
    public void pay() {
   	 System.out.println("支付功能"+pay);
    }
}
class JoldCard{
	 public void pay() {
	   	 System.out.println();
	    }
}
