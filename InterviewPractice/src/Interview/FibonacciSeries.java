package Interview;

public class FibonacciSeries {

	public static void main(String[] args) {
		int num1=0;
		int num2=1;
		int sum=0;
		System.out.println(num1+" "+num2);
		for(int i=2;i<=30;i++) {
			sum=num1+num2;
			System.out.print(" "+sum+" ");
			num1=num2;
			num2=sum;
		}
		
		
	}
	
}
