package coill;

public class PairTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pair<String,String> p1=new Pair<String,String>("name","zhang");
		Pair<String,String> p2=new Pair<String,String>("name","liu");
		System.out.println("比较结果：p1=p2\t"+PairUtil.compare(p1,p2));
		Pair<String,Integer> p3=new Pair<String,Integer>("name",67);
		Pair<String,Integer> p4=new Pair<String,Integer>("name",67);
		System.out.println("比较结果：p3=p4\t"+PairUtil.compare(p3,p4));
		Pair<Integer,String> p5=new Pair<Integer,String>(1,"apple");
		Pair<Integer,String> p6=new Pair<Integer,String>(2,"pear");
		System.out.println("比较结果：p5=p6\t"+PairUtil.compare(p5,p6));
	}

}
