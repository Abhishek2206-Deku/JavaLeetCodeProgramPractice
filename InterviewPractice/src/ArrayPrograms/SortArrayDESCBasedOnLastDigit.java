package ArrayPrograms;
import java.util.*;
public class SortArrayDESCBasedOnLastDigit {
public static void main(String[] args) {
	Integer arr[]= {123,456,845,889};

	Arrays.sort(arr, new Comparator<Integer>() {
		
		public int compare(Integer a, Integer b) {
			int lastA=a%10;
			int lastB=b%10;
			
			if(lastA!=lastB) {
				return lastB-lastA;
			}
			return b-a;
		}
	});
	System.out.println(Arrays.toString(arr));
	}
}
