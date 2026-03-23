package practiceprogram;

public class PrimeNumberClass {

	public static void primeNumber(int n) {
		int c = 0;

		if (n > 0) {
			for (int i = 1; i <= n; i++) {

				if (n % i == 0) {
					c++;
				}
			}
			if (c == 2) {
				System.out.println("Number is prime");
			} else {
				System.out.println("Number is not prime");
			}
		} else {
			System.out.println("Number is not prime");
		}
	}

	public static void primeNumberUsingMath(int n) {
//	A number is prime if it is greater than 1 and has no divisors between 2 and sqrt(n)
		
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (i % n == 0) {
				System.out.println(n + " is not a prime number");
			} else if (i == 1 || i == 2) {
				System.out.println(n + " is  a prime number");
			} else {
				System.out.println(n + " is  a prime number");
			}
		}
	}

	public static void main(String[] args) {
		int n=7;
		primeNumber(n);
		primeNumberUsingMath(n);
	}
}
