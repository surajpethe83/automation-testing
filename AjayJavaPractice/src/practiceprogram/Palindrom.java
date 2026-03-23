package practiceprogram;

public class Palindrom {

	public static void main(String[] args) {
		String s = "madam";
		boolean flag = true;
		int start = 0, end = s.length() - 1;

		while (start < end) {
			if (s.charAt(start) != s.charAt(end)) {
				flag = false;
				break;
			}
			start++;
			end--;
		}

		if (flag == true) {
			System.out.println("String is palindrom " + s);
		} else {
			System.out.println("String is not palindrom " + s);

		}
	}

}
