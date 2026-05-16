
public class Text {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][] =new int[6][];
		a=new int [][]{{1,2},{3,4},{5,6},{7,8},{9,10},{11,12}};
		int max=a[0][0];
		int min=a[0][0];
		int sum=0;
		double avg;
//		数组的便利
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.println (a[i][j]+" ");
				}
			} 
//		求和
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				sum=sum+a[i][j];
				}
			}
		System.out.println("数组之和："+sum);
//		最大值
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		if(a[i][j]>max) {
			max=a[i][j];
		}
		}
			}
		System.out.println("数组的最大值："+max+"");
//		最小值
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
		if(a[i][j]<min) {
			min=a[i][j];
		} 
		}
			}
		System.out.println("数组的最小值："+min+"");
//		平均值
		for(int i=0;i<a .length;i++) {
			for(int j=0;j<a [i].length;j++) {
				sum=sum+a[i][j]; 
				avg=sum/a[i][j];
				System.out.println(""+avg+"");	
		}
			}
	}
	}


