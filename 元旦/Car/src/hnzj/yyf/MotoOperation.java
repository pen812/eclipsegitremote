package hnzj.yyf;

import java.util.Scanner;

public class MotoOperation {
	//定义一个名为motoLeaseOut的方法返回值类型MotoVehicle；motoType用于标示车辆类型
public MotoVehicle motoLeaseOut(String motoType) {
	//声明一个MotoVehicle类型的变量moto,初始化为null,用于存储后续的车辆对象
	MotoVehicle moto=null;
	if(motoType.equals("轿车")) {
		//创建Car类的实例对象并赋值给moto变量
		moto=new Car();
		moto.leaseOutFlow();//调用租车流程
	}else if(motoType.equals("客车")) {
		moto=new Bus();//创建Bus类的实例对象并赋值给moto变量
		moto.leaseOutFlow();//调用租车流程
	}else if(motoType.equals("卡车")) {
		moto=new Trunk();//创建Trunk类的实例对象并赋值给moto变量
		moto.leaseOutFlow();//调用租车流程
	}
	else {
		System.out.println("暂未提供该服务");
	}
	return moto;
}
public static void main(String[]args) {
	Scanner ipt=new Scanner(System.in);
	MotoOperation motoMgr=new MotoOperation();
	MotoVehicle moto=null;//汽车
	System.out.println("****************欢迎光临腾飞汽车租赁公司***************");
	System.out.println("请选择你要租赁的汽车类型：");
	System.out.println("1.轿车\t2.客车\t3.卡车");
	int choose=ipt.nextInt();
	String motoType="";//汽车类型
	if(choose==1) {
		motoType="轿车";
	}else if(choose==2) {
		motoType="客车";
	}else if(choose==3) {
		motoType="卡车";
	}
	else {
		System.out.println("没有这个类型的车");
	}
	moto=motoMgr.motoLeaseOut(motoType);//获得
	System.out.print("请输入你要租赁的天数：");
	int days=ipt.nextInt();
	double money=moto.calRent(days);//租赁费用
	System.out.println("分配给您的汽车车牌号是："+moto.getVehicleId());
	System.out.println("需要支付的租赁费用是："+money+"元");
	
}
}
