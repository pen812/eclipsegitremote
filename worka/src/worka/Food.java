package worka;

public abstract class Food {
private String name;
public void setName(String name) {
	this.name=name;
}
public String getName() {
	return name;
}

public class Fish extends Food{}
public class Boner extends Food{}

public interface Animal{
	void eat (Food food);
}
public class Dog implements Animal{
	public void eat(Food food) {
		System.out.println("狗吃"+food.getName());
	}
}
public class Cat implements Animal{
	public void eat(Food food) {
		System.out.println("猫吃"+food.getName());
	}
}
public class Feeder{
	public void feed(Animal animal,Food food) {
		animal.eat(food);
	}
}
}