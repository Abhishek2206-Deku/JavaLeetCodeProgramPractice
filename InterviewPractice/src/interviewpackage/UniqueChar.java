package interviewpackage;

public class UniqueChar{
	public static void main(String[] args) {
		String str="abhishek";
		for(int i=0;i<str.length();i++) {
			int word=0;
			for(int j=0;j<str.length();j++) {
			if(str.charAt(i)==str.charAt(j) && i!=j) {
				word=1;
				break;
			}
			}
			if(word==0) {
				System.out.println(str.charAt(i));
			}
		}
		
	}
}
