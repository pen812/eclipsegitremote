package hnzj.yyf;

import java.util.Scanner;

public class Trunk extends MotoVehicle{
	//声明私有变量吨
	private double tonnage;
	public double getTonnage() {
		return tonnage;
	}
	public void setTonnage(double tonnage) {
		this.tonnage = tonnage;
	}
	
	public Trunk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Trunk(String vehicleId, String brand, int perRnet, double tonnage) {
		super(vehicleId, brand, perRnet);
		// TODO Auto-generated constructor stub
		this.tonnage=tonnage;
	}
	//定义租金
	@Override
	public float calRent(int days) {
		// TODO Auto-generated method stub
		return(float) (tonnage*this.getPerRnet()*days);
	}
	//定义租金流程
	@Override
	public void leaseOutFlow() {
		// TODO Auto-generated method stub
		Scanner inn=new Scanner(System.in);
		System.out.println("请选择你要租车的品牌：");
		System.out.println("1.解放牌\t2.东风牌");
		//声明一个名为carTypeId的整数变量用来接受用户在键盘输入的整型数据（用来判断选择的租车的品牌：1或2"）
		int carTypeId=inn.nextInt();
		if(carTypeId==1){
			this.setBrand("解放");
		}
		else if(carTypeId==2){
			this.setBrand("东风");
		}
	else {
			System.out.println("对不起，暂时没有此品牌的车");
		}
		System.out.println("请输入卡车的吨数：");
		double tonnage=inn.nextInt();
		this.setTonnage(tonnage);
		if(carTypeId==1) {
			this.setPerRnet(800);
			this.setVehicleId("京GD56557");
		}else {
			this.setPerRnet(700);	
			this.setVehicleId("京GD53456");
		}
	}

}
