package LeetCodePrograms;

public class StringExpansion {
public static void main(String[] args) {
	String input="a2b4c5d6";
	StringBuilder output=new StringBuilder();
	
	for(int i=0;i<input.length();i++) {
		char ch=input.charAt(i);
		
		if(Character.isLetter(ch)) {
			int j=i+1;
			
			if(j<input.length() && Character.isDigit(input.charAt(j))) {
				int count=Character.getNumericValue(input.charAt(j));
				
				for(int k=0;k<count;k++) {
					output.append(ch);
				}
				i++;
			}
		}
	}
	System.out.println("Ouput: " + output);
}
}
