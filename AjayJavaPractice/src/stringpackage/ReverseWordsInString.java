package stringpackage;

public class ReverseWordsInString {
	
	public static void main(String[] args) {
		String s = "Java is programming Language";
		String[] splitString = s.split(" ");
		
		for(int i=splitString.length-1; i>=0; i--) {
			System.out.print(splitString[i] +" ");
		}
	} 
}
