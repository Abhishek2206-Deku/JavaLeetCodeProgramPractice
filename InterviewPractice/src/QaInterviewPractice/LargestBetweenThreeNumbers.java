package QaInterviewPractice;

import java.util.Scanner;

public class LargestBetweenThreeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number: ");
		int n = sc.nextInt();

		System.out.println("Enter second Number: ");
		int m = sc.nextInt();

		System.out.println("Enter Third Number: ");
		int o = sc.nextInt();

//		if(n>m && n>o) {
//			System.out.println("Largest number is :" + n);
//		}
//		else if (m>n && m>o) {
//			System.out.println("Largest Number is :" + m);
//		}
//		else {
//			System.out.println(o);
//		}

//-------------------------------------------------------------------------------------------------------
		// Using Ternary Operator

		int largest = n > m ? n : m;
		int largestTwo = o > largest ? o : largest;
//System.out.println("Largest number is: " + largest);
		System.out.println("Largest Number is: " + largestTwo);
	}
}
