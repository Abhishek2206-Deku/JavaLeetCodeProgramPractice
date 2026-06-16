package ArrayDayone;

public class LargestSmallestElement {

	public static void main(String[] args) {
		int arr[]= {100,50,20,90,76,12};
		
		int min=arr[0];
		int max=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("Max: "+max );
		System.out.println("Min: "+ min);
	}
}
