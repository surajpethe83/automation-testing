package stringpackage;

public class StringReverseWithMethod {
	
	public static void main(String[] args) {
	
		String s = "Ajay Automation";
		
		StringBuilder build = new StringBuilder(s);
		StringBuilder reverse = build.reverse();
		System.out.println(reverse);
		
	}
}
