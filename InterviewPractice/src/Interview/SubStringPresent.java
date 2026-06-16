package Interview;

public class SubStringPresent {

	public static void main(String[] args) {
		String str="I am DEKU";
		String subStr="DEKU";
		System.out.println(checkSubstr(str,subStr));
	}

	private static boolean checkSubstr(String str, String subStr) {
   
		return str.contains(subStr);
	}
}
