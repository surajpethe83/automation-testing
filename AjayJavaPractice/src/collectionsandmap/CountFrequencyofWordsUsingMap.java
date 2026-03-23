package collectionsandmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class CountFrequencyofWordsUsingMap {
	
	public static void main(String[] args) {
		String s = "Ajay Automation Ajay And Automation Java java";
		s = s.toLowerCase();		
		String splitStr[] = s.split(" ");
		Map<String, Integer> map = new HashMap<String, Integer>();

		for(String str : splitStr) {
			
			if(map.containsKey(str)) {
				map.put(str, map.get(str)+1);
			}else {
				map.put(str, 1);
			}				
		}
		
			System.out.println(map);
		}
	}

