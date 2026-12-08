package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> container = new HashMap<>();
    	Map<Character, Integer> counter = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character key : dict.keySet()) {
				if (!container.containsKey(key)) {
					container.put(key, new HashMap<>()); 
				}
				Map<String, Integer> votes = container.get(key);

				for (String s : dict.get(key)) {
					votes.put(s, votes.getOrDefault(s, 0) + 1);
				}
			}
		}

		for (Character key : container.keySet()) {
			int max = 0;
			for (int count : container.get(key).values()) {
				if (count > max) {
					max = count;
				}
			}
			counter.put(key, max);
		}

		return counter;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> sorted = new ArrayList<>(lst);
		Comparator<Integer> cmp = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
		Collections.sort(sorted, cmp);
		return sorted;
	}
}
