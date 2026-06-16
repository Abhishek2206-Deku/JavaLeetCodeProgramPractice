package QaInterviewPractice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = sc.nextInt();
		System.out.println("Before Reverse: " + n);
//		int rev=0;
//		while(n!=0) {
//			rev=rev*10+n%10;
//			n=n/10;
//		}
//		System.out.println("After Reversing the number: "+ rev);
//------------------------------------------------------------------------------------------------------------------------
//---- Using String Buffer Class
		StringBuffer sb = new StringBuffer(String.valueOf(n));
		StringBuffer rev = sb.reverse();
		System.out.println("After Reverse: " + rev);
	}
}
