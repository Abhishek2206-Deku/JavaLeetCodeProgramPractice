package AutomationQA;

public class ReverseString {

	public static void main(String[] args) {
		String quote= "abcdefgh";
		String rev="";
		int len= quote.length();
		
		for(int i= len-1;i>=0;i--) {
			rev= rev+quote.charAt(i);
		}
		System.out.println(rev);
	}
}
