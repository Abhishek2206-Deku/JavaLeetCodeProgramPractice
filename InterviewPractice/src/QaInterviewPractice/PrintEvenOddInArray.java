package QaInterviewPractice;

public class PrintEvenOddInArray {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15 };
		System.out.println("Printing Even Numbers");
		for (int value : arr) {
			if (value % 2 == 0) {
				System.out.println(value);
			}
		}
		System.out.println("Printing Odd Numbers");
		for (int value : arr) {
			if (value % 2 != 0) {
				System.out.println(value);
			}
		}
	}
}
