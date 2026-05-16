package buge01;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class text {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Class<person> persons=person.class;
System.out.println("获取类名==========");
System.out.println(persons.getName());
System.out.println("获取成员变量==========");
Field[] fie=persons.getDeclaredFields();
for(Field field:fie) {
	field.setAccessible(true);
	System.out.println("成员变量"+field);
}
System.out.println("获取成员方法==========");
Method[] ms=persons.getDeclaredMethods();
for(Method method:ms) {
	method.setAccessible(true);
	System.out.println("成员方法"+method);
}
System.out.println("获取构造方法==========");
Constructor[] constructors=persons.getDeclaredConstructors();
for(Constructor constructor:constructors) {
	constructor.setAccessible(true);
	System.out.print("构造方法"+constructor);
}
	}

}
