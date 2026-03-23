package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConvertListtoSet {
	
	public static void main(String[] args) {
	
		int arr[] = {1,2,4,5,2,4,6,1};
		List<Integer> list = Arrays.asList(1,2,4,5,2,4,6,1);
		Set<Integer> set = new HashSet<Integer>(list);
		
		System.out.println(set);
		
	}
}
