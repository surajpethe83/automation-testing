package practiceprogram;

public class ReverseOfNumber {

	public static void main(String[] args) {
		int n = 29874;
		int temp = 0, rev=0;

		while (n > 0) {
			temp = n % 10;
			System.out.print(temp);
			n = n / 10;
		}		

		System.out.println("====================");
		n=123;
		
		while (n > 0) {
			temp = n % 10;
			rev = rev * temp;
			n = n / 10;
		}		
	
		System.out.println(rev);
	
	
	}
}
