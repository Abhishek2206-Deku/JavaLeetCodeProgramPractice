package ArrayPrograms;

import java.util.HashSet;
import java.util.Set;

public class CheckArrayDuplicates {

	public static void main(String[] args) {
		int arr[]= {1,2,4,5,6,7,1,44,31};
		
		Set<Integer>set=new HashSet<Integer>();
		boolean hasDuplicate=false;
		
		for(int num:arr) {
			if(!set.add(num)) {
				hasDuplicate=true;
				System.out.println("Duplicate element found: " + num);
				break;
			}
		}
		if(!hasDuplicate) {
			System.out.println("No duplicate element found");
		}
	}
}
