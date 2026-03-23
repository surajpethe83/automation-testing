package patternprogram;

public class DiamondPyramidPattern {

	public static void main(String[] args) {

		int row = 3;

		for (int i = 1; i <= row; i++) {

			for (int j = i; j < row; j++) {
				System.out.print(" ");
			}

			for (int k = 1; k <= i; k++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		for (int i = 1; i < row; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print(" ");
			}

			for (int k = row; k > i; k--) {
				System.out.print("* ");
			}

			System.out.println();
		}
	}
}
