package ArrayPrograms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonElements {
	public static void main(String[] args) {
		Integer arr1[] = { 1, 2, 4, 5, 6, 7 };
		Integer arr2[] = { 1, 4, 66, 32, 678, 889 };

		Set<Integer> set1 = new HashSet(Arrays.asList(arr1));
		Set<Integer> set2 = new HashSet(Arrays.asList(arr2));

		set1.retainAll(set2);
		System.out.println(set1);

	}
}
