package QaInterviewPractice;

import java.util.Scanner;

public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		int org_num = num;
		int rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num = num / 10;
		}
		System.out.println("After Reverse: " + rev);
//------------------------------------------------------------------------------------
//	StringBuffer sb=new StringBuffer(String.valueOf(num));
//	StringBuffer rev=sb.reverse();
//	System.out.println("After Reverse: "+ rev);

		if (org_num == rev) {
			System.out.println("Palindrome Number");
		} else {
			System.out.println("Not Palindrome");
		}

	}
}
