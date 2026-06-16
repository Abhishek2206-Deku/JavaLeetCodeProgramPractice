package StringProgram;

public class CountSpaceInString {

	public static void main(String[] args) {
		String str=" aa bb xx bb c aeqkfj adka  jfoeog sfjf s ad";
		
		int countSpace=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' ') {
				countSpace++;
			}
		}
		System.out.println(countSpace);
	}
}
