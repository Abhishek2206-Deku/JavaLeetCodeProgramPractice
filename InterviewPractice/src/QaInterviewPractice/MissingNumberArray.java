package QaInterviewPractice;

public class MissingNumberArray {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,6,7,8};
	int sum1=0;
	int sum2=0;
	for(int i=0;i<arr.length;i++) {
		sum1=sum1+arr[i];
	}
	for(int i=0;i<=8;i++) {
		sum2=sum2+i;
	}
	System.out.println("Missing number in array is: " + (sum2 - sum1));
}
}
