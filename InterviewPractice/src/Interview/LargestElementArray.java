package Interview;

public class LargestElementArray {
public static void main(String[] args) {
	int arr[]= {200,1,2,4,5,6,7,8,9,10,45,18,79};
	int TempElement=0;
	int ele=0;
	for(int i=0; i<arr.length;i++) {
		 TempElement=arr[i];
		 if(ele<TempElement) {
			 ele=TempElement;
		 }
	}
	System.out.println(ele);
}
}
