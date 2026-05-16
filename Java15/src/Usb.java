
public class Usb {
	 
	   public class USB{
	    	public void connect() {
	    		System.out.println("设备接入");
	    	}
	    	public void unconnect() {
	    		System.out.println("设备拔出");
	    	}
	    }
	}
	class mouse extends Usb{
		public void  connect() {
			System.out.println("鼠标接入");
		}
		public void unconnect() {
			System.out.println("鼠标拔出");
		}
		public void click() {
			System.out.println("鼠标点击");
		}
	} 
	class keyboard extends Usb{
		public void connect() {
			System.out.println("键盘接入");
		}
		public void unconnect() {
			System.out.println("键盘拔出");
		}
		public void write() {
			System.out.println("键盘打字");
		}

}
	class Computer{
    	public void install(Usb b) {
//    		b. connect();
    		if(b instanceof mouse) {
    			((mouse)b).click();
    		}
    		if(b instanceof mouse) {
    			((keyboard)b).write();
    		}
//    		b.unconnect();
    	}
		
		
		
    }
