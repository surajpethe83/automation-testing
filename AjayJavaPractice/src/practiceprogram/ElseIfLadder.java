package practiceprogram;

public class ElseIfLadder {

	public static void main(String[] args) {

		int a = 50, b = 60, c = 70;
		
		if (a > b && a > c) {
		
			System.out.println("a is greater");
		
		} else if (b > a && b > c) {
		
			System.out.println("b is greater");
		
		} else {
		
			System.out.println("c is greater");
		
		}

	}
}
