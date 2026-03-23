package stringpackage;

public class FrequencyOfEachWord {

	public static void main(String[] args) {

		String s = "Java is good java good powerful";
		s = s.toLowerCase();

		String[] words = s.split(" ");
		boolean[] visit = new boolean[words.length];

		for (int i = 0; i < words.length; i++) {

			if (visit[i] == false) {

				int count = 1;

				for (int j = i + 1; j < words.length; j++) {
					if (words[i].equals(words[j])) {
						count++;
						visit[j] = true;
					}
				}
				System.out.println(words[i] + " " + count);
			}

		}
	}

}
