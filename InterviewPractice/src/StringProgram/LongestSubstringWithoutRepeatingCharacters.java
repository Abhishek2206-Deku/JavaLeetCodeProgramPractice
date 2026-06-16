package StringProgram;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
	public static void main(String[] args) {
		String str = "aabbdaaaauwrrjfhskfaafhrwtq";
		
	Set<Character>set=new HashSet<Character>();
	int left=0;
	int maxLen=0;
	int startIndex=0;
	
	for(int right=0;right<str.length();right++) {
		while(set.contains(str.charAt(right))) {
			set.remove(str.charAt(left));
			left++;
		}
		set.add(str.charAt(right));
		
		if(right-left+1>maxLen) {
			maxLen=right-left+1;
			startIndex=left;
		}
	}
String longestSubString=str.substring(startIndex, startIndex +maxLen);
System.out.println("Longest SubString= "+ longestSubString);
System.out.println("Length of SubString= "+ maxLen);
	}

}
