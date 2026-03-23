package interactivesession;

public class InteractiveClass {

	public static void main(String[] args) {

//		palindromNumber(151);
//		reverseEachWordInSentence("Java used in Automation");

		moveAllZeroToTheEndFromArray();
	}

	public static void moveAllZeroToTheEndFromArray() {
		int a[] = { 0, 1, 2, 0, 4, 0, 1, 10, 0 };
		int zero[] = new int[a.length];
		int n = 0;
		for (int i = 0; i < a.length; i++) { // 0 1

			if (a[i] == 0) { // 0 1
				continue;
			}else {
				zero[n] = a[i];
				n++;
			}
		}

		for(int i=0; i<zero.length; i++) {
			System.out.print(zero[i]);
		}
	}
	
	

	public static void reverseEachWordInSentence(String s) {
//     Reverse each word in sentence
//		input: Java used in Automation
//		output:avaJ desu ni noitamotuA
//		2. reverse each word in sentence

		String[] split = s.split(" ");

		for (String word : split) {

			for (int i = word.length() - 1; i >= 0; i--) {
				System.out.print(word.charAt(i));
			}
			System.out.print(" ");

		}

//		String[] splitString = s.split(" ");
//
//		for (int i = splitString.length - 1; i >= 0; i--) {
//			System.out.print(splitString[i] + " ");
//		}
	}

	public static void palindromNumber(int n) {
//		1. find palindrom number
//		Palindrome of number input 151 out put Palindrome

		int orig = n;
		int revNum, palindrom = 0;

		while (n > 0) {

			revNum = n % 10; // 1 5
			palindrom = revNum + palindrom * 10; // 10 60
			n = n / 10; // 1
		}

		System.out.println(palindrom);

		if (orig == palindrom)
			System.out.println("Palindrom");
		else
			System.out.println("Not Palindrom");
	}
}
