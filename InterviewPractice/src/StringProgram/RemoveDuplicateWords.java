package StringProgram;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateWords {

	public static void main(String[] args) {
		String str="Java is great and Java is powerful and Java is simple";
		
		String words[]=str.split(" ");
		
		Set<String>uniqueWords=new LinkedHashSet<String>(Arrays.asList(words));
		
		String result=String.join(" ", uniqueWords);
		System.out.println(result);
	}
}
