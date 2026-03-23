package stringpackage;

public class StringReverseEachWordsWithMethod {

	public static void main(String[] args) {

		String s = "Ajay Automation";
		StringBuilder build;
		String[] eachWord = s.split(" ");
		
		for(String str : eachWord) {
			build = new StringBuilder(str);
			System.out.print(build.reverse() + " ");
		}
	}
}
