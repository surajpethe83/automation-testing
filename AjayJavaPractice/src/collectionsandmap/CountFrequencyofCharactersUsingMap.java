package collectionsandmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CountFrequencyofCharactersUsingMap {

	public static void main(String[] args) {

		String s = "Ajay Automation";
		String lowerCase = s.toLowerCase();
		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char c : lowerCase.toCharArray()) {
			
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
						
		}

		Iterator<Entry<Character, Integer>> iterator = map.entrySet().iterator();
		
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
	}
}
