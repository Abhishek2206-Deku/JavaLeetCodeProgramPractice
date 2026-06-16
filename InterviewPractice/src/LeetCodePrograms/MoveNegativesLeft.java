package LeetCodePrograms;

import java.util.Arrays;

public class MoveNegativesLeft {
public static void main(String[] args) {
	int arr[]= {-5, 2, 4, -7, 1, 45, -134, -30, 10, 100, 0};
	int j=0;
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]<0) {
			int temp=arr[i];
			arr[j]=arr[i];
			arr[j]=temp;
			j++;
			
		}
	}
	System.out.println(Arrays.toString(arr));
}
}
