package exceptionhandling;

public class FinallyBlockClass {
	
	public static void main(String[] args) {
		
		int a=10, b=0;
		
		try {
		
			System.out.println(a/b);
		
		}catch(ArithmeticException e) {
		
			System.out.println("divided by zero Arithmetic Class " +e);
		
		}catch(Exception e) {
			
			System.out.println("divided by zero - main exception classs " +e);
		
		} finally {
			System.out.println("Finally Block executed");
		}
	}
}
