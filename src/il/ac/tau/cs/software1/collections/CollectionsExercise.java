package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { 
		// Question 14: implement
		Map<Character, Map<String, Integer>> counter_dict = new HashMap<Character, Map<String, Integer>>();
		for (Map<Character, Set<String>> dict : mapsList){
			// for each dict look in all chars
			for (Character character : dict.keySet()){
				if (!(counter_dict.containsKey(character))){
					//for a new char: add him a counter set
					counter_dict.put(character, new HashMap<String, Integer>());
				}

				//count the strings for char
				Map<String, Integer> char_count = counter_dict.get(character);
				for (String s : dict.get(character)){
					if (!(char_count.containsKey(s))){char_count.put(s , 1);}
					else {char_count.put(s , (char_count.get(s) + 1));}
				}
			}
		}

		//create the result_dict and return it
		Map<Character, Integer> result_dict = new HashMap<Character, Integer>();
		for (Character character : counter_dict.keySet()){
			int most_freq = 0;
			Map<String, Integer> char_count = counter_dict.get(character);
			for (String s : char_count.keySet()){
				if (char_count.get(s) > most_freq) {most_freq = char_count.get(s);}
			}
			result_dict.put(character, most_freq);
		}
		return result_dict;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { 
		// Question 15: implement
		List<Integer> weird_list = new ArrayList<Integer>();
		for (int num : lst){
			weird_list.add(num);
		}
		Collections.sort(weird_list, new WeirdCompare(p));
		return weird_list;
	}

	//comparator build for Question 15
	private static class WeirdCompare implements Comparator<Integer>{

		private int p;

		public WeirdCompare(int p){
			this.p = p;
		}

		public int compare(Integer a, Integer b){
			double a_res = Math.cos(a % this.p);
			double b_res = Math.cos(b % this.p);
			if (a_res > b_res) {return 1;}
			else if (b_res > a_res) {return -1;}
			else {return 0;}
		}
	}
}
