package Interview;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayEquals {
public static void main(String[] args) {
	
	int arr1[]= {1,2,3,4,5,6,7,8,9,0};
	int arr2[]= {1,2,3,4,5,6,7,2,8,9,};
	
//	boolean status=Arrays.equals(arr1, arr2);
//	System.out.println(status);
	
	boolean status=true;
	
	if(arr1.length == arr2.length) {
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]!=arr2[i]) {
				status=false;
			}
		}
	}
	else {
		status=false;
	}
	if (status==true) {
		System.out.println("Arrays are equals: "+  status);
	} else {
		System.out.println("Arrays are not equals: "+  status);
	}
}
}
