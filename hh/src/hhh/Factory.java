package hhh;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class Factory {
public static Car getinstance(String className) throws Factory{
	Car car=null;
	String fullclassName;
	Properties pro=new Properties();
	File file=new File("hhh/Car.properties");
	pro.load(new FileInputStream(file));
	fullclassName=pro.getProperty(className);
	car=(Car)Class.forName(fullclassName).newInstance();
	return car;
}
}
