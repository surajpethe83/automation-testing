package practiceprogram;

public class LargestElementInArray {

	public static void main(String[] args) {

		int a[] = { 1, 10, 9, 7, -3, 18, 2 };
		int large = 0;

		for (int i = 0; i < a.length; i++) {
			if(a[i] > large) {
				large=a[i];
			}
		}
	System.out.println("largest number is " + large);
	System.out.format("Largest element is %.2f"+large);
	}
}
