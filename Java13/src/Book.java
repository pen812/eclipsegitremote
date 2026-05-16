
public class Book {
	private String name;
	 private  String author;
	 private double price;
	 private  int amount;
	 public  Book(String name,String author,double price,int amount) {
		 this.name=name;
		 this.author=author;
		 this.price=price;
		 this.amount=amount;
	 }
	 
	 public void setName() {
		 this.name=name;
	 }
	 public String getName() {
			return name; 
		 }
	 public void setAuthor() {
		 this.author=author;
	 }
	 public String getAuthor() {
			return author; 
		 }
	 public void setPrice() {
		 this.price=price;
	 }
	 public double getPrice() {
			return price; 
		 }
	 
	 public void setAmount() {
		 this.amount=amount;
	 }
	 public int getAmount() {
			return amount; 
		 }
	 public double getTotalPrice() {
		 return price*amount;
	 }

	}


