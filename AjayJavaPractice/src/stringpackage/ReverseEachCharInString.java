package stringpackage;

public class ReverseEachCharInString {
	
// ReverseEachCharInString
	
	public static void main(String[] args) {

		String s = "Jave is programming language";
		char rev[] = new char[s.length()];
		String stringArr[] = s.split(" ");
		
		for(String eachWord : stringArr) {
			
			for(int i=eachWord.length()-1; i>=0; i--) {
				rev[i] = eachWord.charAt(i);
				System.out.print(rev[i]);
			}	
			System.out.print(" ");
		}
	}
}
