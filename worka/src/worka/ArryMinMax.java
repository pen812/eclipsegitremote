package worka;

public class ArryMinMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] array= {12,34,567,23};
int max =array[0];
int min =array[0];
for(int i=1;i<array.length;i++) {
	if(array[i]>max) {max=array[i];}
	if(array[i]<min) {min=array[i];}
}
System.out.println("最大值"+max);
System.out.println("最小值"+min);

	}

}
