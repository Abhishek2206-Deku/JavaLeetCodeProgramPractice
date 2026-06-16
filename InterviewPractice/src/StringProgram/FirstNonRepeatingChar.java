package StringProgram;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		String str="aabbccdeef";
		
		Map<Character, Integer>map=new LinkedHashMap<Character, Integer>();
		for(char c:str.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		for(Map.Entry<Character, Integer>entry: map.entrySet()) {
			if(entry.getValue()==1) {
				System.out.println(entry.getKey() +" is the first non repeating character");
				break;
			}
		}
	}
}
