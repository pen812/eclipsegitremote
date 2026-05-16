package coill;

public class PrintArr {

	public static void forArr(int[] arr) {
		// TODO Auto-generated method stub
for(int i=0;i< arr.length;i++) {
	System.out.println(arr[i]+"");
}
System.out.println();
	}
	public static void forArr(double[] arr) {
		// TODO Auto-generated method stub
for(double d:arr) {
	System.out.println(d+"");
}
System.out.println();
	}
	public static void forArr(String[] arr) {
		// TODO Auto-generated method stub
for(String s:arr) {
	System.out.println(s+"");
}
System.out.println();
	}
	public static<T> void forArrGenric(T[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+"");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int[] arr=new int[] {1,8,15,6,3};
		double[] douArr= {10.5,25.1,4.9,1.8};
		String[] strArr= {"��","��","��","��","��"};
		forArr(arr);
		forArr(douArr);
		forArr(strArr);
		Integer[] arr1=new Integer[] {1,2,3,4,5};
		Double[] douArr1= {1.1,2.2,3.3,4.4,5.5};
	    forArrGenric(arr1);
		forArrGenric(douArr1);
		forArrGenric(strArr);

	}
}
