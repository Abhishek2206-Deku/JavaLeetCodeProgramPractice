package ArrayDayone;

public class MissingNumber {
public static void main(String[] args) {
	
//	int arr[]= {1,2,3,4,6,7};
//	
//	int n=arr.length+1;
//	int expectedSum=n*(n+1)/2;
//	int actualSum=0;
//	
//	for(int num:arr ) {
//		actualSum+=num;
//	}
//	System.out.println(expectedSum-actualSum);
	
	
	int arr[]= {101,102,104,105,106};
	int n=arr.length+1;
	int first=arr[0];
	int last=arr[arr.length-1];
	
	int actualSum=0;
	int expectedSum=n*(first+last)/2;
	
	for(int num: arr) {
		actualSum+=num;
	}
	System.out.println(expectedSum-actualSum);
}
}
