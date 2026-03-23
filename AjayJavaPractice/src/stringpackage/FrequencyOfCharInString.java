package stringpackage;

public class FrequencyOfCharInString {

	public static void main(String[] args) {

		String s = "Automation";
		int count = 1;
		boolean arr[] = new boolean[s.length()];

		s = s.toLowerCase();
		for (int i = 0; i < s.length(); i++) { // i=a
			count = 1;
			if (arr[i] == false) {
				for (int j = i + 1; j < s.length(); j++) { // 1, 2,3
					if (s.charAt(i) == s.charAt(j)) { // a==o
						count += 1;
						arr[j] = true;
					}
				}
				System.out.println("count " + s.charAt(i) + " " + count);
			}
		}
		System.out.println("==========================");
		reverStringUsingChar();
	}

	public static void reverStringUsingChar() {

		String s = "Automation";
		s=s.toLowerCase();
		char[] charArray = s.toCharArray();
		int countchar=1;
		
		for (int i = 0; i < charArray.length; i++) { //0
			countchar=1;
			if(charArray[i]=='0')continue; 
				
			for (int j = i + 1; j < charArray.length; j++) { //1,2,3,4,5
				
				if(charArray[i]==charArray[j]) { //a==a
						countchar= countchar+1;
					charArray[j]='0';
				}
			}
			
			System.out.println("Count "+ charArray[i] +" "+  countchar);

		}
	}
}
