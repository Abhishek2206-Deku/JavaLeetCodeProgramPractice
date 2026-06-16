package StringProgram;

import java.util.HashMap;
import java.util.Map;

public class PrintMaxChar {
	public static void main(String[] args) {
String str="ABCDEFGHHAABBBB";

Map<Character, Integer>map=new HashMap<Character, Integer>();
for(char ch:str.toCharArray()) {
	map.put(ch, map.getOrDefault(ch, 0)+1);
}
char maxChar=' ';
int maxOccurance=0;
for(Map.Entry<Character, Integer>entry:map.entrySet()) {
	if(entry.getValue()>maxOccurance) {
		maxChar=entry.getKey();
		maxOccurance=entry.getValue();
	}
}
System.out.println(maxChar +" = "+ maxOccurance);
	}
}
