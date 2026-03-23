package practiceprogram;

public class SumOfDigit {

	public static void main(String[] args) {

		int n = 4356;
		int temp = 0, sum = 0;

		while (n > 0) { // 4356 >0
			temp = n % 10; // 4356%10 = 6
			sum += temp; // 0+6=6
			n = n / 10; // 4356/10 = 435
		}
		
		System.out.println("sum of digit " + sum);
	}
}
