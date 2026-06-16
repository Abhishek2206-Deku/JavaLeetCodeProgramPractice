package LeetCodePrograms;

//Given two strings needle and haystack, return the index of the first occurrence of needle in haystack,
//or -1 if needle is not part of haystack.
//Example 1:
//Input: haystack = "sadbutsad", needle = "sad"
//Output: 0
//Explanation: "sad" occurs at index 0 and 6.
//The first occurrence is at index 0, so we return 0.
//Example 2:
//
//Input: haystack = "leetcode", needle = "leeto"
//Output: -1
//Explanation: "leeto" did not occur in "leetcode", so we return -1.
public class FindIndexofFirstOccurrenceinaString {
	public static void main(String[] args) {
		String first = "happyandhappy";
		String second = "happy";
		System.out.println(firstOccuranceIndex(first, second));
	}

	public static int firstOccuranceIndex(String firstWord, String secondWord) {
		int n = firstWord.length();
		int m = secondWord.length();

		for (int i = 0; i <= n - m; i++) {
			int j = 0;
			while (j < m && firstWord.charAt(i + j) == secondWord.charAt(j)) {
				j++;
			}
			if (j == m) {
				return i;
			}
		}
		return -1;
	}
}
