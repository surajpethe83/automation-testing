package stringpackage;

public class FrequencyOfWordsInString2 {

	public static void main(String[] args) {

		String s = "Java is java program is";
		String[] splitString = s.split(" ");
		boolean flag[] = new boolean[splitString.length];
		int count = 0;

		for (int i = 0; i < splitString.length; i++) {
			count = 1;
			if (flag[i] == false) {
				for (int j = i + 1; j < splitString.length; j++) {
					if (splitString[i].equalsIgnoreCase(splitString[j])) {
						count = count +1;
						flag[j] = true;
					}
				}
				System.out.print(splitString[i] + " " + count);
				System.out.println();

			}
		}
	}
}
