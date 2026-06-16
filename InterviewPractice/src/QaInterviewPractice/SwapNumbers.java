package QaInterviewPractice;

public class SwapNumbers {
	public static void main(String[] args) {
		int a = 20;
		int b = 30;
		System.out.println("Before the Swapping: " + a + " " + b);
//	int temp=a;
//	a=b;
//	b=temp;
//	System.out.println("After Swapping: "+ a + " " +b);
//-----------------------------------------------------------------------------------------------------------
// Without using Third Variable
//	a=a+b;
//	b=a-b;
//	a=a-b;
//	System.out.println("After Swapping: "+ a+" "+ b);
//------------------------------------------------------------------------------------------------------------
//	a=a^b;
//	b=a^b;
//	a=a^b;
//	System.out.println("After Swapping: "+ a +" " +b);
//------------------------------------------------------------------------------------------------------------	
		b = a + b - (a = b);
		System.out.println("After Swapping: " + a + " " + b);
	}
}
