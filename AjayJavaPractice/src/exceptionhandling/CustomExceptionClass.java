package exceptionhandling;

public class CustomExceptionClass {
	
	public static void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			
	throw new InvalidAgeException("Invalid vote age"); //calling Invalid Age Exception.java class
		}
	}

	public static void main(String[] args) {
		int age=15;
		try {
			checkAge(age);
			
		} catch (InvalidAgeException e) {
			
			System.out.println(e);
		}
	}
	
}
