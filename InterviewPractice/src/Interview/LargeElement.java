package Interview;

public class LargeElement {
	public static void main(String[] args) {
		int arr[]= {1,728,3,5,67,84,234,74,733,5,17,8888};
		int ele=0;
		int largeEle=0;
		
		for(int i=0;i<arr.length;i++) {
			ele=arr[i];
			if(ele>largeEle) {
				largeEle=ele;
			}
		}
		System.out.println(largeEle);
	}
}
