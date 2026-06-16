package LeetCodePrograms;

import java.util.Arrays;

public class TwoPointerArrayRearrangement {
	public static void main(String[] args) {
		int arr[] = { 5, 2, 4, 7, 1, 10, 0, 30, 45, 100, 134 };
		int j=0;
		
		for(int i=0;i<arr.length;i++) {
			if(!containsZero(arr[i])) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				
				j++;
			}
		}
System.out.println("Sorted Array: "+ Arrays.toString(arr));
	}

	private static boolean containsZero(int num) {
		
		if(num==0) return true;
		
		while(num>0) {
			if(num%10==0) {
				return true;
			}
			num=num/10;
		}
		return false;
	}
}
