package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// Helper map: for every key c, and every string s,
		// in how many dictionaries is c mapped to s?
		// For the example in the assignment: 'a' -> {"tt"=1, "kk"=2, "mm"=1}
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (!counts.containsKey(c)) {
					// every key gets an entry, even if its set is empty (its value will be 0)
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> countsOfC = counts.get(c);
				for (String s : dict.get(c)) {
					// a Set holds each string at most once, so one dictionary adds at most 1
					if (countsOfC.containsKey(s)) {
						countsOfC.put(s, countsOfC.get(s) + 1);
					} else {
						countsOfC.put(s, 1);
					}
				}
			}
		}

		// The value of c is the largest count among its strings (0 if it has none)
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counts.keySet()) {
			int max = 0;
			for (int count : counts.get(c).values()) {
				max = Math.max(max, count);
			}
			result.put(c, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// Copy first: Collections.sort sorts the list it gets, in place
		List<Integer> result = new ArrayList<>(lst);

		// The comparator answers "which of a and b comes first?":
		// negative -> a first, positive -> b first, 0 -> keep their order
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));

		// Collections.sort is stable: elements that compare as 0 (same remainder,
		// so the same cosine) stay in the order they had in lst
		return result;
	}
}
