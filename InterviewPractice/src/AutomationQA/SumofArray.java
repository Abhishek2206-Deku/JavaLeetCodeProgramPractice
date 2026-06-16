package AutomationQA;

public class SumofArray {

	public static void main(String[] args) {
		int arr[]= {19,238,424,1,274,23,43};
		int sum=0;
		
		for(int i=0;i<arr.length-1;i++) {
			sum=sum+arr[i];
		}
		System.out.println(sum);
	}
}
