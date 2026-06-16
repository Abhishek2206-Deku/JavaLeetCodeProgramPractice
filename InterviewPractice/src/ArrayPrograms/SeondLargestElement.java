package ArrayPrograms;

public class SeondLargestElement {

	public static void main(String[] args) {
		int arr[] = { 100, 23, 45, 758, 65, 54 };

		int largest = Integer.MIN_VALUE;
		int secondL = Integer.MIN_VALUE;

		for (int num : arr) {
			if (num > largest) {
				secondL = largest;
				largest = num;
			} else if (num > secondL && num != largest) {
				secondL = num;
			}
		}
		if (secondL == Integer.MIN_VALUE) {
			System.out.println("No Second largest element found");
		}

		System.out.println("Second Largest Element in the array: " + secondL);
	}
}
