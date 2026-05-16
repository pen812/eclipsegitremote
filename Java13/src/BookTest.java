
public class BookTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Book b1=new Book("Java","张三",30,2000);
         b1.getTotalPrice();
         System.out.println("书名为"+b1.getName()+"，作者是"+b1.getAuthor()+"，单价为"+b1.getPrice()+"，数量为"+b1.getAmount());
         System.out.println("图书的总价是"+b1.getTotalPrice());
	}

}
