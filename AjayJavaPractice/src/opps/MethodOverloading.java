package opps;

public class MethodOverloading {

	public void add(int a, int b) {
		System.out.println("Sum of 2 numbers " + (a + b));
	}

	public static void add(int a, int b, int c) {
		System.out.println("Sum of 3 numbers " + (a + b + c));
	}

	public static void add(double a, double b) {
		System.out.println("Sum of 2 numbers " + (a + b));
	}

	public static void main(String[] args) {
		MethodOverloading o = new MethodOverloading();
		o.add(4, 3);
		o.add(5, 2, 4);
		o.add(4.2, 5.4);
	}

}
