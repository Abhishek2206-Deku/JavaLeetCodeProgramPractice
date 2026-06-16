package StringProgram;

import java.util.HashMap;
import java.util.Map;

public class MaxCharCount {
public static void main(String[] args) {
	String ste="aabbccddaaaannttyeuo";
	Map<Character, Integer>map=new HashMap<Character, Integer>();
	
	for(char c: ste.toCharArray() ) {
		map.put(c, map.getOrDefault(c, 0)+1);
	}
	char maxChar=' ';
	int maxCount=0;
	
	for(Map.Entry<Character, Integer>entry:map.entrySet()) {
		if(entry.getValue()>maxCount) {
			maxCount=entry.getValue();
			maxChar=entry.getKey();
		}
	}
	System.out.println(maxChar +" > contains the highest frequency: "+ maxCount);
}
}
