package patternprogram;

public class InventedTriangle {
/* 4321
432
43
4  */
	
	public static void main(String[] args) {

		for (int i = 1; i < 5; i++) {
			for (int j = 4; j >= i; j--) {
				System.out.print(i);
			}
			System.out.println();
		}
	}
}
