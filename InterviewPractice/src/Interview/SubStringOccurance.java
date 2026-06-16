package Interview;

public class SubStringOccurance {

	public static void main(String[] args) {
		String str="I am Deku. Hey. My name is Deku, Deku > Deku";
		String subStr= "Deku";
		
		int indexOccurance= indexCountOccurance(str, subStr);
		System.out.println(indexOccurance);
	}
	
	public static int indexCountOccurance(String str, String subStr) {
		
		int count=0;
		int index=0;
		
		if(str== null || subStr==null || subStr.isEmpty())
		{
			return 0;
		}
		
		while( (index = str.indexOf(subStr, index)) != -1) {
			
			count++;
			index +=subStr.length(); 
		}
		return count;
		
	}
}
