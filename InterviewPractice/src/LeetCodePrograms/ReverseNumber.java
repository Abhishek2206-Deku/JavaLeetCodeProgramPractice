package LeetCodePrograms;

// Over flow check Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the
//value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
//Assume the environment does not allow you to store 64-bit integers (signed or unsigned).

public class ReverseNumber {
	public static void main(String[] args) {
		int num = -55242;
		System.out.println(reverseNumber(num));
	}

	private static int reverseNumber(int num) {

		int rev = 0;
		while (num != 0) {
			int digit = num % 10;
			num = num / 10;

			if (rev > Integer.MAX_VALUE / 10 || rev == Integer.MAX_VALUE && digit > 7) {
				return 0;
			}
			if (rev < Integer.MIN_VALUE / 10 || rev == Integer.MIN_VALUE && digit < -8) {
				return 0;
			}
			rev = rev * 10 + digit;
		}
		return rev;
	}
}
