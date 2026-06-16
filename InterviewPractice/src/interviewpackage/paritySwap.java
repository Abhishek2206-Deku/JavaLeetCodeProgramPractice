package interviewpackage;

public class paritySwap {
	public static void main(String[] args) {
		String s1 = "abcdba";
		String s2 = "cabdab";
		
		int even[]=new int [26];
		int odd[]=new int [26];
		
		for(int i=0;i<s1.length();i++) {
			if(i%2==0) {
				even[s1.charAt(i)-'a']++;
				even[s2.charAt(i)-'a']--;
			}
			else {}
			odd[s1.charAt(i)-'a']++;
			odd[s2.charAt(i)-'a']--;
		}
		boolean flag=true;
		for(int i=0;i<26;i++) {
			if(even[i]!=0 || odd[i]!=0) {
				flag=false;
				break;
			}
		}
		if(flag) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
}
