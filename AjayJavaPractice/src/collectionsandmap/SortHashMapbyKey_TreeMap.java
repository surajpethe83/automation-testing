package collectionsandmap;

import java.util.Map;
import java.util.TreeMap;

public class SortHashMapbyKey_TreeMap {
	
	public static void main(String[] args) {
	
		String s = "ABC BCA CAB CBA ACB BAC";
		s = s.toLowerCase();
		
		Map<String, Integer> map = new TreeMap<String, Integer>();
		
		for(String str: s.split(" ")) {
			
			if(map.containsKey(str)) {
				map.put(str, map.get(str)+1);
			}else {
				map.put(str, 1);
			}
		}
		System.out.println(map);
	
	}
}
