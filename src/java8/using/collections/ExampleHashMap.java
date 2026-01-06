package java8.using.collections;

import java.util.HashMap;
import java.util.Iterator;

public class ExampleHashMap {

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<>();
		
		map.put(1, "Suni");
		map.put(2, "Ananad");
		map.put(3, "Ammu");
		map.put(4, "Chinnu");
		
		
		//Get method to retrive the data
		System.out.println(map.get(3));
		
		//Remove method
		map.remove(4);
		
		//Check the key is exist or not
		System.out.println(map.containsKey(1));
		
		//Iterate over map
		for(Integer key: map.keySet()) {
			System.out.println(key + " -> "+ map.get(key));
		}
		
		
	}
}
