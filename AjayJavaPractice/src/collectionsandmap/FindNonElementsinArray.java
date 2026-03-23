package collectionsandmap;

import java.util.HashMap;
import java.util.Map;

public class FindNonElementsinArray {

	public static void main(String[] args) {

		int arr[] = { 2, 2, 3, 4, 3, 4, 5, 6, 5, 2, 0, 1, 9 };

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int n : arr) {

			if (map.containsKey(n)) {
				map.put(n, map.get(n) + 1);
			} else {
				map.put(n, 1);
			}
		}

		System.out.println("Find Non Repeating Elements in Array");
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() == 1) {
				System.out.println(entry.getKey());
			}
		}
	}
}
