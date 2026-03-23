package practiceprogram;

public class StaticKeyword {

	public static class StaticClass {

		public static void dis() {
			System.out.println("Static class");				
		}

	}

	static int x = 10;
	int y = 10;

	StaticKeyword() {
		System.out.println("Constructor");
	}

	public void display() {
		System.out.println("Normal Method");
		int a = 10;
		System.out.println(++a + " " + (++x));
	}

	static {
		System.out.println("static Block");
	}

	public static void print() {
		x = 11;
		System.out.println("Static method");
	}

	public static void main(String[] args) {
		StaticKeyword s = new StaticKeyword();
		StaticKeyword.StaticClass.dis();
		s.display();

		s.y = 11;

		StaticKeyword.print();
		StaticKeyword s1 = new StaticKeyword();

		s1.display();

	}

}