package worka;

public class BubbleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] numbers= {5,3,8,6,2,9,1,7,4,0};
for(int i=0;i<numbers.length-1;i++) {
	for(int j=0;j<numbers.length-i-1;j++) {
	if(numbers[j]>numbers[j+1]) {
		int temp=numbers[j];
		numbers[j]=numbers[j+1];
		numbers[j+1]=temp;
	}	
		
	}
	
}
System.out.println("从小到大排序后的结果：");
for(int number:numbers) {
	System.out.println(number+"");

}
	}

}
