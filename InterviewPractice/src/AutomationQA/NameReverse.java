package AutomationQA;

public class NameReverse {

	public static void main(String[] args) {
		String name="lamaS kehsihbA si eman yM";
//		StringBuilder sb= new StringBuilder(name);
//		
//		System.out.println( sb.reverse());
		
		String rev="";
		int len=name.length();
		
		for(int i=len-1;i>=0;i--) {
			rev=rev+name.charAt(i);
		}
		System.out.println(rev);
	}
}
