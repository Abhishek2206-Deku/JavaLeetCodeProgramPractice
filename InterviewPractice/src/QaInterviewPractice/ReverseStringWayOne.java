package QaInterviewPractice;

public class ReverseStringWayOne {

	public static void main(String[] args) {
		String str = " kehsihbA si eman ym";
		//String rev = "";
//		
//		int len=str.length();
//		
//		for(int i=len-1; i>=0; i--) {
//			rev=rev + str.charAt(i);
//		}
//		System.out.println("Reverse String = "+ rev);
//	
//---------------------------------------------------------------------------------------------------------------------
		// Reverse String Using character Array

//		char ch[]=str.toCharArray();
//		int len=ch.length;
//		
//		for(int i=len-1;i>=0;i--) {
//			rev=rev+ch[i];
//		}
//		System.out.println("Reverse String Array is: "+ rev);
//--------------------------------------------------------------------------------------------------------------------
		// Reverse a String Using StringBuffer class

		StringBuffer sb = new StringBuffer(str);
		System.out.println(sb.reverse());
	}
}
