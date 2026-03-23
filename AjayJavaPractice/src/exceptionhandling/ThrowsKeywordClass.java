package exceptionhandling;

public class ThrowsKeywordClass {

	public static void checkNum(int n) throws Exception {

		if (n < 0) {
			throw new Exception("Negative Number");
		}
		System.out.println("Positive Number");
	}

	public static void main(String[] args) {
		try {
			checkNum(-5);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
		}
	}

}
