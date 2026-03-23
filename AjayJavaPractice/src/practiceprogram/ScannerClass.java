package practiceprogram;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		int a, b, c;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		a = sc.nextInt();
		b = sc.nextInt();
		c = a + b;
		System.out.println("sum= " + c);
		
//		==============================
		String s1, s2;
		System.out.println("Enter 2 string ");
		s1 = sc.next();
		s2 = sc.nextLine();
		
		System.out.println(s1  + s2);
		
		
		
	}
}
