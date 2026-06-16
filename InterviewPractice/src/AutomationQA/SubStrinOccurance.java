package AutomationQA;

public class SubStrinOccurance {

	public static void main(String[] args) {
		String str="I am Abhishek, My name is Abhishek";
		String subStr="Abhishek";
		
		int indexSubstrOccur= subStrOccurance(str, subStr);
		System.out.println(indexSubstrOccur);
	}

	private static int subStrOccurance(String str, String subStr) {
		
		if(str==null || subStr==null || subStr.isEmpty()) {
		
			return 0;
		}
		int count=0;
		int index=0;
		
		while((index= str.indexOf(subStr, index)) !=-1) {
			count++;
			index+=subStr.length();
		}
		return count;
	}
}
