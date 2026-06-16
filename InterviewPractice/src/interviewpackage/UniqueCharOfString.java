package interviewpackage;

import java.util.HashSet;
import java.util.Set;

public class UniqueCharOfString {

	public static int findUniqueChar(String str) {
		if(str==null || str.length()==0) {
			return 0;
		}
		
		Set<Character> set=new HashSet<Character>();
		
		for(int i=0;i<str.length();i++) {
			set.add(str.charAt(i));
		}
		return set.size();
	}
	public static void main(String[] args) {
		String str="abhishek";
		System.out.println(findUniqueChar(str));
	}
}
