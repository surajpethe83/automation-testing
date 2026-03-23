package practiceprogram;

public class AccessSpecifier {

	int x, y;

	public AccessSpecifier(int a, int b) {
		x = a;
		y = b;
		System.out.println("inside constructor");
	}

	public void sum(int a, int b) {

		int c = a + b;
		System.out.println("sum " + c);

	}

	public static void main(String[] args) {

		System.out.println("Main method calling");
		AccessSpecifier obj = new AccessSpecifier(5, 8);
		
		System.out.println(obj.x + " " + obj.y);

		obj.sum(3, 5);
	}

}
