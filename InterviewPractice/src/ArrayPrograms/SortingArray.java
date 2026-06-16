package ArrayPrograms;

import java.util.Arrays;
import java.util.Collections;

public class SortingArray {
	public static void main(String[] args) {
		Integer arr[] = { 12, 90, 83, 29, 73, 74, 95, 64, 88 };
//	Arrays.sort(arr);
//	System.out.println(Arrays.toString(arr));

		// Printing in Reverse order or Descending order
		Arrays.sort(arr, Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));

	}
}
