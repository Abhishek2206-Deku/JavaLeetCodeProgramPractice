package AutomationQA;

public class PalindromeNumber {

	public static void main(String[] args) {
		int num=1217;
		int org_num=num;
		int rev=0;
		while(num!=0) {
			rev=rev*10+num%10;
			num=num/10;
		}
		if(rev==org_num) {
			System.out.println("Pallindrome Number");
		}
		else {
			System.out.println("Not a Palindrome Number");
		}
	}
}
