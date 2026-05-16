package buge01;

public class person {
public person() {
		super();
		// TODO Auto-generated constructor stub
	}
public person(String name, String sex, int age) {
		super();
		this.name = name;
		this.sex = sex;
		this.age = age;
	}
private String name;
private String sex;
private int age;
public void say() {
	System.out.println("hello"+name);
}
public void age() {
	System.out.println("我的年龄为："+age);
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getSex() {
	return sex;
}
public void setSex(String sex) {
	this.sex = sex;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
}
