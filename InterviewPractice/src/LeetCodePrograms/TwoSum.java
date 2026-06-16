package LeetCodePrograms;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
public static void main(String[] args) {
	int arr[]= {1,4,5,7,8,2};
	int target=9;
	
	Map<Integer,Integer>map=new HashMap<Integer, Integer>();
	for(int i=0;i<arr.length;i++) {
		int remaining=target-arr[i];
		if(map.containsKey(remaining)) {
			System.out.println("pairs: " + map.get(remaining) + ","+i);
		}
		map.put(arr[i],i);
	}
	
}
}
