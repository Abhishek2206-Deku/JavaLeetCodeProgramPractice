package StringProgram;

public class LongestPalindromeSubString {
	public static void main(String[] args) {
		String str = "abshfbjadhiqiababajfjqkqk";
		String result = longestPalindrome(str);
		System.out.println("Longest Palindromic SubString: " + result);
	}

	public static String longestPalindrome(String s) {
		if (s == null || s.length() == 0) {
			return null;
		}
		String longest = "";
		for (int i = 0; i < s.length(); i++) {
			String odd = expand(s, i, i);
			String even = expand(s, i, i + 1);

			if (odd.length() > longest.length()) {
				longest = odd;
			}
			if (even.length() > longest.length()) {
				longest = even;
			}
		}
		return longest;
	}

	public static String expand(String s, int left, int right) {
		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}
		return s.substring(left + 1, right);
	}
}
