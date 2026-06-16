package StringProgram;

public class LongestConsecutiveCharOccurance {
	public static void main(String[] args) {
		String str = "aabbccsaaaaahsfkffswaaahfswr";

		int maxLen = 0;
		char maxChar = str.charAt(0);
		int count = 0;

		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == 'a') {
				count++;
			} else {
				count = 0;
			}
			if (count > maxLen) {
				maxLen = count;
				maxChar = str.charAt(i);
			}

		}
		System.out.println(maxChar + " = " + maxLen);
	}
}
