package StringProgram;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args) {
		String str="programming";
		Set<Character>set=new LinkedHashSet<Character>();
		for(char c:str.toCharArray()) {
			set.add(c);
		}
		StringBuilder sb=new StringBuilder();
		for(char ch:set) {
			sb.append(ch);
			sb.toString();
		}
		System.out.println(sb);
	}
}
