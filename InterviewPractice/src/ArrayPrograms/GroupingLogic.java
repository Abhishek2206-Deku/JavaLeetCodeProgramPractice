package ArrayPrograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GroupingLogic {
public static void main(String[] args) {
	String input[]= {"one", "two", "four","eight", "nine","twelve","fiveteen"};
	
	Map<Integer, List<String>>map=new HashMap<Integer, List<String>>();
	for(String str:input) {
		int len=str.length();
		map.putIfAbsent(len, new ArrayList<String>());
		map.get(len).add(str);
	}
	 for(Map.Entry<Integer, List<String>>entry:map.entrySet()) {
		 System.out.println(entry.getKey()+" = "+entry.getValue());
	 }
}
}
