package StringProgram;

import java.util.HashMap;
import java.util.Map;

public class CoundEachCharString {
	public static void main(String[] args) {

		String str="abbcccddddeeeee";
		
		Map<Character, Integer>map= new HashMap<Character, Integer>();
		for(char c: str.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		for(Map.Entry<Character, Integer>entry:map.entrySet()) {
			System.out.println(entry.getKey() +" = "+ entry.getValue());
		}
	}
}
