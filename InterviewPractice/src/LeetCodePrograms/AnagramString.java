package LeetCodePrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class AnagramString {
	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "siilent";

		if (s1.length() != s2.length()) {
			System.out.println("Not an Anagram String");
			return;
		}

		Map<Character, Integer> map1 = new LinkedHashMap<Character, Integer>();
		for (char ch : s1.toCharArray()) {
			map1.put(ch, map1.getOrDefault(ch, 0) + 1);
		}

		Map<Character, Integer> map2 = new LinkedHashMap<Character, Integer>();
		for (char ch : s2.toCharArray()) {
			map2.put(ch, map2.getOrDefault(ch, 0) + 1);
		}
		if (map1.equals(map2)) {
			System.out.println("Anagram String");
		} else {
			System.out.println("Not an Anagram String");
		}
	}
}
