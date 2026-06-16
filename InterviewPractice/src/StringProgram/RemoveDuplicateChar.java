package StringProgram;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateChar {

	public static void main(String[] args) {
		String str="aabbaabbccccddeffhgjskkgg";
		
		Set<Character>set=new LinkedHashSet<Character>();
		for(char s:str.toCharArray()) {
			set.add(s);
		}
		StringBuilder sb=new StringBuilder();
		for(char ch:set) {
			sb.append(ch);
			sb.toString();
		}
		System.out.println(sb);
	}
}
