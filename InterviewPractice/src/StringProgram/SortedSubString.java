package StringProgram;

public class SortedSubString {
	public static void main(String[] args) {
		String str = "hello world i am superman";
		String words[] = str.split(" ");
		StringBuilder result = new StringBuilder();

		for (String word : words) {
			char arr[] = word.toCharArray();

			for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr.length - 1; j++) {
					if (arr[j] > arr[j + 1]) {
						char temp = arr[j];
						arr[j] = arr[j + 1];
						arr[j + 1] = temp;
					}
				}
			}
			result.append(new String(arr)).append(" ");
		}
		System.out.println("Sorted SubString in the String: " + result.toString().trim());
	}
}
