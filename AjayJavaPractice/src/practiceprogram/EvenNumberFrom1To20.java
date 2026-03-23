package practiceprogram;

public class EvenNumberFrom1To20 {

	public static void main(String[] args) {

		System.out.println("========= Even Numbers ==================");

		for(int i=1; i<=20; i++) {
		
			if(i%2==0) {
				System.out.println(i);
			}
		}
		
		System.out.println("========= Odd Numbers ==================");
		
		for(int i=1; i<=20; i++) {
			
			if(i%2!=0) {
				System.out.println(i);
			}
		}
		
	}
}
