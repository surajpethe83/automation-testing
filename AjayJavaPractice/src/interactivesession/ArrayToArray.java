package interactivesession;

public class ArrayToArray {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		int[] arr2 = arr;

		arr2[0] = 10;

		System.out.println(arr[0]);
	
//	==============================
	
		for(int i = 0; i < 3; i++) {
		    System.out.print(i);
		    i++;
		}
	
//		==============================
	
		int[] arr = {1,2,3};
		int[] arr3 = arr;

		arr3[0] = 10;

		System.out.println(arr[0]);
		
	}
	
//	==============================

	
}
