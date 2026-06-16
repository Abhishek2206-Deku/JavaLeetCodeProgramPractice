package LeetCodePrograms;

import java.util.Arrays;

public class MovingZeroToLast {
	public static void main(String[] args) {
		int arr[]= {5, 2, 4, 7, 1, 0,45, 134, 30, 10, 100};
		
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		System.out.println(Arrays.toString(arr));
}
}
