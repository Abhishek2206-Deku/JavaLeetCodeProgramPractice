package AutomationQA;

public class SubstringExist {

	public static void main(String[] args) {
		String str="Hello world";
		String substr="world";
		
		System.out.println(isSubString(str,substr));
	}

	private static boolean isSubString(String str,String substr) {
		
		boolean status= str.contains(substr);
		return status;
	}
}
