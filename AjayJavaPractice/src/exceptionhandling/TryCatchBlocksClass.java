package exceptionhandling;


//Object
//└── Throwable
//     ├── Error
//     └── Exception
//          ├── RuntimeException
//          │     ├── ArithmeticException
//          │     ├── NullPointerException
//          │     ├── ArrayIndexOutOfBoundsException
//          │     ├── StringIndexOutOfBoundsException
//          │     └── NumberFormatException
//          │
//          ├── IOException
//          │     ├── FileNotFoundException
//          │     └── EOFException
//          │
//          ├── SQLException
//          ├── ClassNotFoundException
//          └── InterruptedException




public class TryCatchBlocksClass {

	public static void main(String[] args) {
	
		int a=10, b=0;
		
		try {
		
			System.out.println(a/b);
		
		}catch(ArithmeticException e) {
		
			System.out.println("divided by zero Arithmetic Class" +e);
		
		}catch(Exception e) {
			
			System.out.println("divided by zero - main exception classs" +e);
		
		}		
	}
}
