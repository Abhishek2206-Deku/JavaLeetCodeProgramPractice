package LeetCodePrograms;

import java.util.ArrayList;
import java.util.List;

public class WordsWithinTwoEditsOfDictionary {
	public static void main(String[] args) {
		String queries[] = { "word", "note", "ants", "wood" };
		String[] dictionary = { "wood", "joke", "moat" };
		List<String> result = twoEdits(queries, dictionary);
		System.out.println(result);
	}

	private static List<String> twoEdits(String[] queries, String[] dictionary) {
		List<String> result = new ArrayList<String>();

		for (String que : queries) {
			for (String dict : dictionary) {
				if (isMatch(que, dict)) {
					result.add(que);
				}
			}
		}
		return result;
	}

	private static boolean isMatch(String s1, String s2) {
		int diff = 0;

		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) != s2.charAt(i)) {
				diff++;
			}
			if (diff > 2) {
				return false;
			}
		}
		return true;
	}
}
