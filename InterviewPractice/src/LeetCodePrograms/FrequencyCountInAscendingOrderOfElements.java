package LeetCodePrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class FrequencyCountInAscendingOrderOfElements {
	public static void main(String[] args) {
		   int[] arr = {8, 3, 9, 0, 0, 0, 2, 2, 3, 8};
		   
		   Map<Integer, Integer>map=new HashMap<Integer, Integer>();
		   for(int n:arr) {
			   map.put(n, map.getOrDefault(n, 0)+1);
		   }
		   
		   //sorting the map
		   TreeMap<Integer, Integer>sortedMap=new TreeMap<Integer, Integer>(map);
		   for(Map.Entry<Integer, Integer>entry:sortedMap.entrySet()) {
			   System.out.println(entry.getKey()+" , "+ entry.getValue());
		   }
	}
}
