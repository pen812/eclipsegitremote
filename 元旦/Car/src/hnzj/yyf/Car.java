package hnzj.yyf;

import java.util.Scanner;

public class Car extends MotoVehicle{
	//租车型号
	private String type;
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Car() {
		super();
	}
	public Car(String vehicleId,String brand,int perRent,String type) {
		super(vehicleId,brand,perRent);
		this.type=type;
	}
	//计算租金
	@Override
	public float calRent(int days) {
		// TODO Auto-generated method stub
		//定义折扣变量
		float rate;
		if(days>150) 
			rate=0.7f;
		else if(days>30)
			rate=0.8f;
		else if(days>7)
			rate=0.9f;
		else;
			rate=1;
		return this.getPerRnet()*days*rate;
	}
	//租车流程
	@Override
	public void leaseOutFlow() {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("请选择你要租车的品牌：");
		System.out.println("1.宝马\t2.别克");
		//声明一个名为carTypeId的整数变量用来接受用户在键盘输入的整型数据（用来判断选择的租车的品牌：1或2"）
		int carTypeId=input.nextInt();
		switch(carTypeId) {
		case 1:
			this.setBrand("宝马");
			System.out.println("请选择你要租车的型号：");
			System.out.println("1.550i\t2.X6");
			//声明一个名为carTypeId的整数变量用来接受用户在键盘输入的整型数据（用来判断选择的租车的型号：1或2"）
			carTypeId=input.nextInt();
			if(carTypeId==1) {
				this.setType("550i");
				this.setPerRnet(600);
				this.setVehicleId("京CNY3284");
			}else if(carTypeId==2) {
				this.setType("X6");
				this.setPerRnet(800);
				this.setVehicleId("京NY28588");
			}
			else {
				System.out.println("没有这个型号的车可以出租");
			}
			break;
		case 2:
			this.setBrand("别克");
			System.out.println("请选择你要租车的型号：");
			System.out.println("1.林荫大道\t2.GL8");
			carTypeId=input.nextInt();
			if(carTypeId==1) {
				this.setType("林荫大道");
				this.setPerRnet(300);
				this.setVehicleId("京NT37465");
			}else if(carTypeId==2) {
				this.setType("GL8");
				this.setPerRnet(500);
				this.setVehicleId("京NT96968");
			}
			else {
				System.out.println("没有这个型号的车可以出租");
			}
			break;
			default:
				System.out.println("没有这个品牌的车可以出租");
		}
	}
	}