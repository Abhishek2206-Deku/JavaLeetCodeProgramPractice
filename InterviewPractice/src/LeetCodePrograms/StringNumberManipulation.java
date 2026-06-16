package LeetCodePrograms;

public class StringNumberManipulation {
public static void main(String[] args) {
	String input="abc123";
	String output="cba321";
	
	StringBuilder letter=new StringBuilder();
	StringBuilder digit=new StringBuilder();
	
	for(char ch:input.toCharArray()) {
		if(Character.isLetter(ch)) {
			letter.append(ch);
		}
		if(Character.isDigit(ch)) {
			digit.append(ch);
		}
	}
	letter.reverse();
	digit.reverse();
	output=letter.toString()+digit.toString();
	System.out.println(output);
}
}
