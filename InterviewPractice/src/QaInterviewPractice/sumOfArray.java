package QaInterviewPractice;

public class sumOfArray {
	public static void main(String[] args) {
		int arr[] = { 32, 1, 424, 592, 11, 684, 37, 1292 };
		int sum = 0;
		for (int i = 0; i <= arr.length - 1; i++) {
			sum = sum + arr[i];
		}
		System.out.println(sum);

//	for(int value:arr) {
//		sum=sum+value;
//	}
//	System.out.println(sum);
	}
}
