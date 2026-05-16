
public class Animal {
	String name;
	public void eat() {
		System.out.println(name+"吃饭");
	}
	public void sleep() {
		System.out.println(name+"睡觉");
	}
	public void move() {
		System.out.println(name+"移动");
	}
	}
	class Rabbit extends Animal{
		
		public void move(){
			System.out.println(name+"睡觉");
		}
		public void eat() {
			System.out.println(name+"吃饭");
		}
	}
	class Tiger extends Animal{
		public void move(){
			System.out.println(name+"睡觉");
		}
		public void eat() {
			System.out.println(name+"吃饭");
		}
	}
	class eagle extends Animal{
		public void move(){
			System.out.println(name+"睡觉");
		}
		public void eat() {
			System.out.println(name+"吃饭");
		}

}
