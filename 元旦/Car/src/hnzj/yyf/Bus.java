package hnzj.yyf;

import java.util.Scanner;

public class Bus extends MotoVehicle{
	//定义座位数量
	private int seatCount;
	//封装
	public int getSeatCount() {
		return seatCount;
	}
	public void setSeatCount(int seatCount) {
		this.seatCount = seatCount;
	}
	//构造方法
	public Bus() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Bus(String vehicleId, String brand, int perRnet,int seatCount) {
		super(vehicleId, brand, perRnet);
		// TODO Auto-generated constructor stub
		this.seatCount=seatCount;
	}
//	public Bus(String seatCount) {
//		super();
//		this.seatCount=seatCount;
//	}
	//计算日租金
	@Override
	public float calRent(int days) {
		// TODO Auto-generated method stub
		float rate;
		if(days>=150) 
			rate=0.6f;
		else if(days>=30)
			rate=0.7f;
		else if(days>=7)
			rate=0.8f;
		else if(days>=3)
			rate=0.9f;
		else;
			rate=1;
		return this.getPerRnet()*days*rate;
	}
	//租车流程
	@Override
	public void leaseOutFlow() {
		// TODO Auto-generated method stub
		Scanner in=new Scanner(System.in);
		System.out.println("请选择你要租车的品牌：");
		System.out.println("1.金杯/t2.金龙");
		//声明一个整型变量用于存储用户选择的租车品牌
		int busBrandId=in.nextInt();
		if(busBrandId==1) {
			this.setBrand("金杯");
		}else if(busBrandId==2) {
			this.setBrand("金龙");
		}else {
			System.out.println("没有这个品牌的车");
		}
			System.out.println("请选择你要租车的座位数：");
			int seatCount=in.nextInt();
			//如果客户输入的座位数<=16
			if(seatCount<=16) {
				//设置座位数是16
				this.setSeatCount(16);
				this.setPerRnet(800);
			//如果品牌是金杯
				if(busBrandId==1) {
					this.setVehicleId("京6566754");
				}else {
				//如果品牌是金龙
					this.setVehicleId("京8696997");
				}
			}
			//如果客户输入的座位数>16
			else{
				//设置座位数是34
				this.setSeatCount(34);
				this.setPerRnet(1500);
			}
			//如果品牌是金杯
				if(busBrandId==1) {
					this.setVehicleId("京9696996");
				}else {
				//如果品牌是金龙
					this.setVehicleId("京8696998");
			}
	}
}