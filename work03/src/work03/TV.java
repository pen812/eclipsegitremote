package work03;

public class TV {
    String brand;
    float size;
    String channel;
    public String changechannel(String a) {
    	return channel=a;
    }
    public void display() {
    	System.out.println("电视的品牌"+brand);
    	System.out.println("电视的尺寸"+size);
    	System.out.println("电视的当前频道"+channel);
    }
}
