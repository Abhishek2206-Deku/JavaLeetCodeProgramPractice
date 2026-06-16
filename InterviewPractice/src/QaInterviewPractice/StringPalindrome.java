package QaInterviewPractice;

import java.util.Scanner;

public class StringPalindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String str = sc.nextLine();
		String org_Str = str;
		int len = str.length();
		String rev = "";

		for (int i = len - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		System.out.println("After String Reverse: " + rev);
		if (org_Str.equals(rev)) {
			System.out.println("Palindrome String");
		} else {
			System.out.println("Not a Palindrome String");
		}
	}
}
