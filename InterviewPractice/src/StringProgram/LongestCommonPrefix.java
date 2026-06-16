package StringProgram;

public class LongestCommonPrefix {
	public static void main(String[] args) {
String strs[]= {"flower","flow","float"};
System.out.println(longestCommonPrefix(strs));
	}

	private static String longestCommonPrefix(String strs[]) {
	if(strs==null || strs.length==0) {
		return "Empty String";
	}
	String prefix=strs[0];
	for(int i=1;i<strs.length;i++) {
		while(!strs[i].startsWith(prefix)) {
			prefix=prefix.substring(0, prefix.length()-1);
			if(prefix.isEmpty()) {
				return "No Common Prefix Found";
			}
		}
	}
		return prefix;
	}
}
