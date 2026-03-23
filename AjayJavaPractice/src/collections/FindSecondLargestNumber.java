package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FindSecondLargestNumber {

	public static void main(String[] args) {
	
		List<Integer> list = Arrays.asList(1,4,12,5,3,11,6,5,4,7,9);
		
		Collections.sort(list);
		System.out.println(list.get(list.size()-2));
		
//		==============================================
//		============= without using inbuild methods =============
		int max=0, secondLarge=0;
		
		for(int n : list) {
			if(n>max) {
				secondLarge = max;
				max=n;
			}
		}
		System.out.println(secondLarge);
	}
}
