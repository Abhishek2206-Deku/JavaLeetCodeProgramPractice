package StringProgram;

import java.util.HashMap;
import java.util.Map;

public class CountFreqOfEachWord {

	public static void main(String[] args) {
		String str="aabbccddeeooggkkkkkddaa";
		Map<Character, Integer>map=new HashMap<Character, Integer>();
		for(char c:str.toCharArray()) {
			map.put(c,map.getOrDefault(c,0)+1);
		}
		System.out.println(map);
	}
}
