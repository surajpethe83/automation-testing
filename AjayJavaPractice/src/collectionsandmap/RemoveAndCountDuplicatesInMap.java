package collectionsandmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class RemoveAndCountDuplicatesInMap {
	
	public static void main(String[] args) {
	
		String s = "Ajay Automation Ajay Selenium And Ajay Java Automation Ajay Selenium Program";
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		Map<String, Integer> duplicate = new HashMap<String, Integer>();

		for(String str : s.split(" ")) {
		
			if(map.containsKey(str)) {
				map.put(str, map.get(str)+1);
			}else {
				map.put(str, 1);
			}
		}
	
Iterator<Entry<String, Integer>> iterator = map.entrySet().iterator();
	
	while(iterator.hasNext()) {
		if(iterator.next().getValue()!=1) {
			duplicate.put(iterator.next().getKey(), iterator.next().getValue());
		}
	}

		System.out.println("Original Map" + map);
		System.out.println("duplicate Map" + duplicate);
	
	}
}
