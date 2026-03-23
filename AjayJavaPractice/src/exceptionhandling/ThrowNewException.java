package exceptionhandling;

public class ThrowNewException {

	public static void main(String[] args) {
		try {
			int m = 20;

			if (m < 50) {
				throw new Exception("fail ");
			}
		} catch (Exception e) {
			System.out.println("Failed Marks " + e);
		}
	}
}
