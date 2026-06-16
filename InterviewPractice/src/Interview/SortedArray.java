package Interview;

public class SortedArray {

	public static void main(String[] args) {
		int arr[]= {739,35,5,1,2,93,98,47,76,18,63,647,54};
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
			System.out.print(" " +sortedArray+ " ");
		}
		

	}
}
