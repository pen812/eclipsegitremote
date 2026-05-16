package coill;

public interface Calculator<T> {
public T and(T a,T b);

public class CalculatorInteger implements Calculator<Integer>{

	@Override
	public Integer and(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a+b;
	}
	
}
public class CalculatorString implements Calculator<String>{

	@Override
	public String and(String a, String b) {
		// TODO Auto-generated method stub
		return a+b;
	}
	
}
public class TestCalculator{
	public static void main(String[] args) {
		CalculatorInteger ci=new CalculatorInteger();
		Integer val=ci.and(10,20);
		System.out.println(val);
		CalculatorString cs=new CalculatorString();
		String string=cs.and("湖北","武汉");
		System.out.println(string);
	}
}
}
