package stringpackage;

public class FrequencyOfEachWordInString {

	public static void main(String[] args) {
		String s = "Java is java program language";
		s = s.toLowerCase();
		int count = 0;
		boolean flag[] = new boolean[s.length()];

		for (int i = 0; i < s.length(); i++) {
			
			if (flag[i] == false && s.charAt(i) != ' ') {
				count = 1;
				for (int j = i + 1; j < s.length(); j++) {

					if (s.charAt(i) == s.charAt(j)) {
						count ++;
						flag[j] = true;
					}
				}
				
				System.out.print(s.charAt(i) + "=" + count + " ");
				
			}
		}
	}
}
