
public interface Animal {
	 String name="";
     void info();
        }
     interface Color {
     void  black();
        }
     interface  Action extends Animal,Color{
	 void shout();
        }
     class Dog implements Action{
	 public void info() {
		System.out.println("狗");
	    }
	 public void black() {
		System.out.println("狗是棕色的");
		}
     public void shout() {
		System.out.println("狗会汪汪汪叫");
		}
	     }

