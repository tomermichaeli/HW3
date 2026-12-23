package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Character character = entry.getKey();
				Map<String, Integer> stringCounts = counts.computeIfAbsent(character, key -> new HashMap<>());
				for (String string : entry.getValue()) {
					stringCounts.merge(string, 1, Integer::sum);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int maxCount = 0;
			for (int count : entry.getValue().values()) {
				maxCount = Math.max(maxCount, count);
			}
			result.put(entry.getKey(), maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a,b) -> {
			double aMod = Math.cos(a % p);
			double bMod = Math.cos(b % p);
			return Double.compare(aMod, bMod);
		});

		return result;
	}
}
