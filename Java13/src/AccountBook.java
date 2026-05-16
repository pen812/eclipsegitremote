
public class AccountBook {
	String accountname;
    double income;
    double outcome;
    double compute;
    public void setAccountname(String accountname) {
    	
    	this.accountname=accountname;
    	
    }
   
    public void setIncome(double income) {
    	
    	if(income>0) {
        	this.income=income;}
        	else {System.out.println("错误");}
    }
    public void setOutcome( double outcome) {
    	if(income>0) {
        	this.outcome=outcome;}
        	else {System.out.println("错误");}
    }
    
    public double getCompute() {
    	return  compute=income-outcome;
    }
    public void showMessage() {
    	System.out.println("名称"+accountname+"收入"+income+"支出"+outcome+"余额"+ compute);
    }
    
}


