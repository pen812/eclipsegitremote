package coill;

public class Box2<T,S> {
private T key;
private S value;
public T getKey() {
	return key;
}
public void setKey(T key) {
	this.key = key;
}
public S getValue() {
	return value;
}
public void setValue(S value) {
	this.value = value;
}
public Box2(T key,S value) {
	super();
	this.key=key;
	this.value=value;
}
public String toString() {
	return "Box2[key="+key+",value="+value+"]";
}

public static void main(String[]args) {
Box2<String,String> b1=new Box2<String,String>("10010","zhangsan");
Box2<Integer,String> b2=new Box2<Integer,String>(10010,"zhangsan");
Box2<Integer,Double> b3=new Box2<Integer,Double>(10010,3.3d);
System.out.println(b1);
System.out.println(b2);
System.out.println(b3);

}
}