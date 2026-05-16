package aa;

import java.util.Scanner;

public class LuckyAudience {
public static String[]storeAudienceNames(){
	Scanner sc =new Scanner(System.in);
	String[]names=new String[3];
	for(int i=0;i<3;i++) {
		System.out.println("存储第"+(i+1)+"个姓名：");
		names[i]=sc.next();
	}
	return names;
}
public static void viewAudienceNames(String[]names) {
	for(int i=0;i<names.length;i++) {
		System.out.println("第"+(i+1)+"个观众姓名："+names[i]);
	}
}
public static void main(String[]args) {
	System.out.println("------抽取幸运观众------");
	String[]audienceNames=storeAudienceNames();
	viewAudienceNames(audienceNames);
	String luckyAudience=selectLuckyAudience(audienceNames);

}
private static String selectLuckyAudience(String[] audienceNames) {
	// TODO Auto-generated method stub
	return null;
}
}
