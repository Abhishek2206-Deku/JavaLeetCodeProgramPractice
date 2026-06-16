package ArrayPrograms;

import java.util.Arrays;
import java.util.HashMap;

// Input: nums = [2,7,11,15], target = 9 Output: [0,1] Explanation: Because
// nums[0] + nums[1] == 9, we return [0, 1]

public class TwoSum {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5,6,7,8,9};
	int target=6;
	int result[]= TwoSum(arr,target);
	System.out.println("Target Sum: "+ Arrays.toString(result));
}

private static int[] TwoSum(int[] arr, int target) {
HashMap<Integer, Integer>map=new HashMap<Integer, Integer>();
for(int i=0;i<arr.length;i++) {
	int remaining=target-arr[i];
	
	if(map.containsKey(remaining)) {
		return new int[] {map.get(remaining),i};
	}
	map.put(arr[i], i);
}
	return new int[] {};
}

}
