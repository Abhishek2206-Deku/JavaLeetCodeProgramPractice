package interviewpackage;

import java.util.ArrayList;
import java.util.List;

public class queryDict {
	public static void main(String[] args) {
		
		String queries[] = { "word", "note", "ants", "wood" };
		String dictionary[] = { "goat", "elephant", "Lion" };
		
		List<String>result=new ArrayList<String>();
		
		for(String q:queries) {
			for(String d:dictionary) {
				int diff=0;
				for(int i=0;i<q.length();i++) {
					if(q.charAt(i)!=d.charAt(i)) {
						diff++;
					}
					if(diff>2) {
						break;
					}
				}
				if(diff<=2) {
					result.add(q);
					break;
				}
			}
		}
		if(result.isEmpty()) {
			System.out.println("False");
		}
		else {
			System.out.println("True: "+ result);
		}
	}
}
