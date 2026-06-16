package LeetCodePrograms;

import java.util.HashSet;
import java.util.Set;

public class TwoNumsfindIndexValue {
public static void main(String[] args) {
	int arr[]= {1,2,4,6,8,4,9};
	int target=10;
	
	Set<Integer>set=new HashSet<Integer>();
	for(int num:arr) {
		int remaining=target-num;
		if(set.contains(remaining)) {
			System.out.println("Pairs Index Value: "+remaining +','+ num );
		}
		set.add(num);
	}
}
}
