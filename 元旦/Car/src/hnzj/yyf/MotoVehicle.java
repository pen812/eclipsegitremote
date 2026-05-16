package hnzj.yyf;

public abstract class MotoVehicle {
	//车牌号
	private String vehicleId;
	//品牌
	private String brand;
	//日租金
	private int perRnet;
	//对各个属性进行封装
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPerRnet() {
		return perRnet;
	}
	public void setPerRnet(int perRnet) {
		this.perRnet = perRnet;
	}
	//构造方法
	public MotoVehicle() {
		super();
		// TODO Auto-generated constructor stub
	}
	public MotoVehicle(String vehicleId, String brand, int perRnet) {
		super();
		this.vehicleId = vehicleId;
		this.brand = brand;
		this.perRnet = perRnet;
	}
	//计算租金
	public abstract float calRent(int days);
	//租车流程
	public abstract void leaseOutFlow();
}
