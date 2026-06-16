package AutomationQA;

import java.math.BigInteger;

public class CountDigit {
	public static void main(String[] args) {

		// for large number
		BigInteger veryLargeNumber = new BigInteger("12344532534738");
		int count = 0;

		while (veryLargeNumber.compareTo(veryLargeNumber.ZERO) > 0) {
			veryLargeNumber = veryLargeNumber.divide(BigInteger.TEN);
			count++;
		}
		System.out.println(count);

// for limit range of data
//while(veryLargeNumber > 0) {
//	number=number/10;
//	count++;
//}
//System.out.println(count);
	}
}
