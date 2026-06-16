package LeetCodePrograms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class QueryDictBruteFOrce {
	public static void main(String[] args) {
		String queries[] = { "word", "note", "ants", "wood" };
		String dictionary[] = { "wood", "moad", "joke" };
		List<String>result=twoEdits(queries,dictionary);
		System.out.println(result);
	}

	private static List<String> twoEdits(String[] queries, String[] dictionary) {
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
		return result;
	}
}
