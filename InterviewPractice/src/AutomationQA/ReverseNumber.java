package AutomationQA;

public class ReverseNumber {

	public static void main(String[] args) {
		int num=7302;
	
		StringBuffer sb=new StringBuffer(String.valueOf(num));
		StringBuffer rev=sb.reverse();
		System.out.println(rev);
	}
}
