package StringProgram;

public class RevreseEachWord {

	public static void main(String[] args) {
		String str="Java is a programming language";
		
		String split[]=str.split(" ");
		String result="";
		
		for(String word:split) {
			String reverse="";
			for(int i=0;i<word.length();i++) {
				reverse=word.charAt(i)+reverse;
				
			}
			result+=reverse+" ";
		}
		System.out.println("After Reverse: " + result.trim());
	}
}
