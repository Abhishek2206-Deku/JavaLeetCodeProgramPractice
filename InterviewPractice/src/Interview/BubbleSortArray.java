package Interview;

public class BubbleSortArray {
public static void main(String[] args) {
	// Sorting an array from Ascending to Descending Order
	
	int arr[]= {85,43,21,435,11,5,3,654,7,1,8};
	int temp=0;
	for(int i=0;i<arr.length-1;i++) {
		for(int j=0;j<arr.length-1-i;j++) {
			if(arr[j]>arr[j+1]) {
			temp=arr[j];
			arr[j]=arr[j+1];
			arr[j+1]=temp;
			}
		}
	}
	System.out.println("Sorted Array: ");
	for(int sortedArray : arr) {
		System.out.print(" "+sortedArray+" ");
	}
}
}
