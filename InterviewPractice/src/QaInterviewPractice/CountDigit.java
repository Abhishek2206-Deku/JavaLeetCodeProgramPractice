package QaInterviewPractice;

public class CountDigit {

	public static void main(String[] args) {
		int num = 121313424;
		int count = 0;
		while (num > 0) {
			num = num / 10;
			count++;
		}
		System.out.println("Number of Digits: " + count);
	}
}
