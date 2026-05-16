package CRUD;

public class User {
private Integer id;
private String name;
private Integer age;
//构造方法（新增时id自增，所以传null）
public User(Integer id,String name,Integer age) {
	this.id=id;
	this.name=name;
	this.age=age;
}
//仅需name和age的getter
public String getName() {
	return name;
}
public Integer getAge() {
	return age;
}

}
