package QaInterviewPractice;

public class ReverseLettersOnly {

	public static void main(String[] args) {
		String str = "abc#$%@1234def";

		char ch[] = str.toCharArray();
		int left = 0;
		int right = ch.length - 1;

		while (left < right) {
			if (!Character.isLetter(ch[left])) {
				left++;
			} else if (!Character.isLetter(ch[right])) {
				right--;
			} else {
				char temp = ch[left];
				ch[left] = ch[right];
				ch[right] = temp;

				left++;
				right--;
			}
		}
		System.out.println(new String(ch));
	}
}
