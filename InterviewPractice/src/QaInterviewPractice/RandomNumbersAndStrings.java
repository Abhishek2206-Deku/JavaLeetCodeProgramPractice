package QaInterviewPractice;

import java.util.Random;

public class RandomNumbersAndStrings {
	public static void main(String[] args) {
		Random ran = new Random();
		int num = ran.nextInt();
		System.out.println(num);
		double dec = Math.random();
		System.out.println(+dec);
	}
}
