package StringProgram;

public class ReverseString {

	public static void main(String[] args) {
		String str = "ABCDEFGH";
		StringBuilder sb = new StringBuilder(str);
		System.out.println(sb.reverse());
	}
}
