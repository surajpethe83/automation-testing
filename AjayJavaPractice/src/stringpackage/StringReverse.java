package stringpackage;

public class StringReverse {

	public static void main(String[] args) {
		String s="Ajay Automates 321";
		for(int i=s.length()-1;i>=0;i--) {
			System.out.print(s.charAt(i));
		}
		System.out.println();
		StringBuilder s1=new StringBuilder(s);
		System.out.println(s1.reverse());
	}
}
