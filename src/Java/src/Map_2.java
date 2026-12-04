import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

/**
 * @author arvindhvelrajan
 * @code This class contains all the method implementations for Map-2 will exist.
 */
public class Map_2 extends HelperMethods
{
	public void welcome()
	{
		System.out.println("\n\nMap-2 Methods");
		System.out.println("----------------\n");
	}

	/**
	 * Given an array of strings, return a Map<String, Integer> containing a key for every different string in the array, always with the value 0. For example the string "hello" makes the pair "hello":0. We'll do more complicated counting later, but for this problem the value is simply 0.
	 *
	 * word0(["a", "b", "a", "b"]) → {"a": 0, "b": 0}
	 * word0(["a", "b", "a", "c", "b"]) → {"a": 0, "b": 0, "c": 0}
	 * word0(["c", "b", "a"]) → {"a": 0, "b": 0, "c": 0}
	 */
	public Map<String, Integer> word0(String[] strings)
	{
		Map<String, Integer> map = new HashMap<String, Integer>();
		for(String str : strings)
		{
			map.put(str, 0);
		}
		return map;
	}

	/**
	 * Given an array of strings, return a Map<String, Integer> containing a key for every different string in the array, and the value is that string's length.
	 *
	 * wordLen(["a", "bb", "a", "bb"]) → {"bb": 2, "a": 1}
	 * wordLen(["this", "and", "that", "and"]) → {"that": 4, "and": 3, "this": 4}
	 * wordLen(["code", "code", "code", "bug"]) → {"code": 4, "bug": 3}
	 */
	public Map<String, Integer> wordLen(String[] strings)
	{
		Map<String, Integer> map = new HashMap<>();
		for(String str : strings)
		{
			map.put(str, str.length());
		}
		return map;
	}

	/**
	 * Given an array of non-empty strings, create and return a Map<String, String> as follows: for each string add its first character as a key with its last character as the value.
	 *
	 * pairs(["code", "bug"]) → {"b": "g", "c": "e"}
	 * pairs(["man", "moon", "main"]) → {"m": "n"}
	 * pairs(["man", "moon", "good", "night"]) → {"g": "d", "m": "n", "n": "t"}
	 */
	public Map<String, String> pairs(String[] strings)
	{
		Map<String, String> map =  new HashMap<>();
		for(String str : strings)
		{
			String first = String.valueOf(str.charAt(0));
			String last = String.valueOf(str.charAt(str.length() - 1));
			map.put(first, last);
		}
		return map;
	}

	/**
	 * The classic word-count algorithm: given an array of strings, return a Map<String, Integer> with a key for each different string, with the value the number of times that string appears in the array.
	 *
	 * wordCount(["a", "b", "a", "c", "b"]) → {"a": 2, "b": 2, "c": 1}
	 * wordCount(["c", "b", "a"]) → {"a": 1, "b": 1, "c": 1}
	 * wordCount(["c", "c", "c", "c"]) → {"c": 4}
	 */
	public Map<String, Integer> wordCount(String[] strings)
	{
		Map<String, Integer> map = new HashMap<>();
		for(String str : strings)
		{
			if(map.containsKey(str))
			{
				int count = map.get(str);
				map.put(str, count + 1);
			}
			else
			{
				map.put(str, 1);
			}
		}
		return map;
	}

	/**
	 * Given an array of non-empty strings, return a Map<String, String> with a key for every different first character seen, with the value of all the strings starting with that character appended together in the order they appear in the array.
	 *
	 * firstChar(["salt", "tea", "soda", "toast"]) → {"s": "saltsoda", "t": "teatoast"}
	 * firstChar(["aa", "bb", "cc", "aAA", "cCC", "d"]) → {"a": "aaaAA", "b": "bb", "c": "cccCC", "d": "d"}
	 * firstChar([]) → {}
	 */
	public Map<String, String> firstChar(String[] strings)
	{
		Map<String, String> map = new HashMap<>();
		for(String string : strings)
		{
			String key = String.valueOf(string.charAt(0));
			if(map.containsKey(key))
			{
				String val = map.get(key) + string;
				map.put(key, val);
			}
			else
			{
				map.put(key, string);
			}
		}
		return map;
	}

	/**
	 * Loop over the given array of strings to build a result string like this: when a string appears the 2nd, 4th, 6th, etc. time in the array, append the string to the result. Return the empty string if no string appears a 2nd time.
	 *
	 * wordAppend(["a", "b", "a"]) → "a"
	 * wordAppend(["a", "b", "a", "c", "a", "d", "a"]) → "aa"
	 * wordAppend(["a", "", "a"]) → "a"
	 */
	public String wordAppend(String[] strings)
	{
		Map<String, Integer> map = new HashMap<>();
		String result = "";
		for(int i = 0; i < strings.length; i++)
		{
			String key = strings[i];
			if(map.containsKey(key))
			{
				int val = map.get(key);
				val++;
				if(val % 2 == 0)
				{
					result += key;
				}
				map.put(key, val);
			}
			else
			{
				map.put(key, 1);
			}
		}
		return result;
	}

	/**
	 * Given an array of strings, return a Map<String, Boolean> where each different string is a key and its value is true if that string appears 2 or more times in the array.
	 *
	 * wordMultiple(["a", "b", "a", "c", "b"]) → {"a": true, "b": true, "c": false}
	 * wordMultiple(["c", "b", "a"]) → {"a": false, "b": false, "c": false}
	 * wordMultiple(["c", "c", "c", "c"]) → {"c": true}
	 */
	public Map<String, Boolean> wordMultiple(String[] strings)
	{
		Map<String, Integer> counts = new HashMap<>();
		Map<String, Boolean> result = new HashMap<>();
		for(String key : strings)
		{
			if(counts.containsKey(key))
			{
				int val = counts.get(key);
				val++;
				counts.put(key, val);
			}
			else
			{
				counts.put(key, 1);
			}
			result.put(key, counts.get(key) >= 2);
		}
		return result;
	}

	/**
	 * We'll say that 2 strings "match" if they are non-empty and their first chars are the same. Loop over and then return the given array of non-empty strings as follows: if a string matches an earlier string in the array, swap the 2 strings in the array. When a position in the array has been swapped, it no longer matches anything. Using a map, this can be solved making just one pass over the array. More difficult than it looks.
	 *
	 * allSwap(["ab", "ac"]) → ["ac", "ab"]
	 * allSwap(["ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"]) → ["ay", "by", "cy", "cx", "bx", "ax", "azz", "aaa"]
	 * allSwap(["ax", "bx", "ay", "by", "ai", "aj", "bx", "by"]) → ["ay", "by", "ax", "bx", "aj", "ai", "by", "bx"]
	 */
	public String[] allSwap(String[] strings)
	{
		Map<String, Integer> map = new HashMap<>();
		for(int i = 0; i < strings.length; i++)
		{

			String key = String.valueOf(strings[i].charAt(0));

			if(map.containsKey(key))
			{
				// swap
				int pos = map.get(key);
				String tmp = strings[pos];
				strings[pos] = strings[i];
				strings[i] = tmp ;
				// delete
				map.remove(key);
			}
			else
			{
				map.put(key, i);
			}
		}
		return strings;
	}

	/**
	 * We'll say that 2 strings "match" if they are non-empty and their first chars are the same. Loop over and then return the given array of non-empty strings as follows: if a string matches an earlier string in the array, swap the 2 strings in the array. A particular first char can only cause 1 swap, so once a char has caused a swap, its later swaps are disabled. Using a map, this can be solved making just one pass over the array. More difficult than it looks.
	 *
	 * firstSwap(["ab", "ac"]) → ["ac", "ab"]
	 * firstSwap(["ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"]) → ["ay", "by", "cy", "cx", "bx", "ax", "aaa", "azz"]
	 * firstSwap(["ax", "bx", "ay", "by", "ai", "aj", "bx", "by"]) → ["ay", "by", "ax", "bx", "ai", "aj", "bx", "by"]
	 */
	public String[] firstSwap(String[] strings)
	{
		Map<String, Integer> map = new HashMap<>();
		for(int i = 0; i < strings.length; i++)
		{
			String key = String.valueOf(strings[i].charAt(0));
			if(map.containsKey(key))
			{
				int val = map.get(key);
				if(val == -1)
				{
					continue;
				}
				int pos = map.get(key);
				String tmp = strings[pos];
				strings[pos] = strings[i];
				strings[i] = tmp ;
				// set a flag
				map.put(key, -1);
			}
			else
			{
				map.put(key, i);
			}
		}
		return strings;
	}

	/**
	 * @param args an array of command-line arguments passed to the program
	 */
	public void main(String[] args)
	{
		resetCallCount();
		welcome();
		printMethod("word0");
		System.out.println("word0(" + quoteList(Arrays.asList("a", "b", "a", "b")) + ") -> " + quoteMap(word0(new String[] {"a", "b", "a", "b"})));
		System.out.println("word0(" + quoteList(Arrays.asList("a", "b", "a", "c", "b")) + ") -> " + quoteMap(word0(new String[] {"a", "b", "a", "c", "b"})));
		System.out.println("word0(" + quoteList(Arrays.asList("c", "b", "a")) + ") -> " + quoteMap(word0(new String[] {"c", "b", "a"})));
		System.out.println("word0(" + quoteList(Arrays.asList("c", "c", "c", "c")) + ") -> " + quoteMap(word0(new String[] {"c", "c", "c", "c"})));
		System.out.println("word0(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(word0(new String[] {})));
		printMethod("wordLen");
		System.out.println("wordLen(" + quoteList(Arrays.asList("a", "bb", "a", "bb")) + ") -> " + quoteMap(wordLen(new String[]{"a", "bb", "a", "bb"})));
		System.out.println("wordLen(" + quoteList(Arrays.asList("this", "and", "that", "and")) + ") -> " + quoteMap(wordLen(new String[]{"this", "and", "that", "and"})));
		System.out.println("wordLen(" + quoteList(Arrays.asList("code", "code", "code", "bug")) + ") -> " + quoteMap(wordLen(new String[]{"code", "code", "code", "bug"})));
		System.out.println("wordLen(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(wordLen(new String[]{})));
		System.out.println("wordLen(" + quoteList(Arrays.asList("z")) + ") -> " + quoteMap(wordLen(new String[]{"z"})));
		printMethod("pairs");
		System.out.println("pairs(" + quoteList(Arrays.asList("code", "bug")) + ") -> " + quoteMap(pairs(new String[]{"code", "bug"})));
		System.out.println("pairs(" + quoteList(Arrays.asList("man", "moon", "main")) + ") -> " + quoteMap(pairs(new String[]{"man", "moon", "main"})));
		System.out.println("pairs(" + quoteList(Arrays.asList("man", "moon", "good", "night")) + ") -> " + quoteMap(pairs(new String[]{"man", "moon", "good", "night"})));
		System.out.println("pairs(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(pairs(new String[]{})));
		System.out.println("pairs(" + quoteList(Arrays.asList("a", "b")) + ") -> " + quoteMap(pairs(new String[]{"a", "b"})));
		System.out.println("pairs(" + quoteList(Arrays.asList("are", "codes", "and", "cods")) + ") -> " + quoteMap(pairs(new String[]{"are", "codes", "and", "cods"})));
		System.out.println("pairs(" + quoteList(Arrays.asList("apple", "banana", "tea", "coffee")) + ") -> " + quoteMap(pairs(new String[]{"apple", "banana", "tea", "coffee"})));
		printMethod("wordCount");
		System.out.println("wordCount(" + quoteList(Arrays.asList("a", "b", "a", "c", "b")) + ") -> " + quoteMap(wordCount(new String[]{"a", "b", "a", "c", "b"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("c", "b", "a")) + ") -> " + quoteMap(wordCount(new String[]{"c", "b", "a"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("c", "c", "c", "c")) + ") -> " + quoteMap(wordCount(new String[]{"c", "c", "c", "c"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(wordCount(new String[]{})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("this", "and", "this", "")) + ") -> " + quoteMap(wordCount(new String[]{"this", "and", "this", ""})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("x", "y", "x", "Y", "X")) + ") -> " + quoteMap(wordCount(new String[]{"x", "y", "x", "Y", "X"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("123", "0", "123", "1")) + ") -> " + quoteMap(wordCount(new String[]{"123", "0", "123", "1"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("d", "a", "e", "d", "a", "d", "b", "b", "z", "a", "a", "b", "z", "x", "b", "f", "x", "two", "b", "one", "two")) + ") -> " + quoteMap(wordCount(new String[]{"d", "a", "e", "d", "a", "d", "b", "b", "z", "a", "a", "b", "z", "x", "b", "f", "x", "two", "b", "one", "two"})));
		System.out.println("wordCount(" + quoteList(Arrays.asList("apple", "banana", "apple", "apple", "tea", "coffee", "banana")) + ") -> " + quoteMap(wordCount(new String[]{"apple", "banana", "apple", "apple", "tea", "coffee", "banana"})));
		printMethod("firstChar");
		System.out.println("firstChar(" + quoteList(Arrays.asList("salt", "tea", "soda", "toast")) + ") -> " + quoteMap(firstChar(new String[]{"salt", "tea", "soda", "toast"})));
		System.out.println("firstChar(" + quoteList(Arrays.asList("aa", "bb", "cc", "aAA", "cCC", "d")) + ") -> " + quoteMap(firstChar(new String[]{"aa", "bb", "cc", "aAA", "cCC", "d"})));
		System.out.println("firstChar(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(firstChar(new String[]{})));
		System.out.println("firstChar(" + quoteList(Arrays.asList("apple", "bells", "salt", "aardvark", "bells", "sun", "zen", "bells")) + ") -> " + quoteMap(firstChar(new String[]{"apple", "bells", "salt", "aardvark", "bells", "sun", "zen", "bells"})));
		printMethod("wordAppend");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "a")) + ") -> \"" + wordAppend(new String[]{"a", "b", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "a", "c", "a", "d", "a")) + ") -> \"" + wordAppend(new String[]{"a", "b", "a", "c", "a", "d", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "", "a")) + ") -> \"" + wordAppend(new String[]{"a", "", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList()) + ") -> \"" + wordAppend(new String[]{}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "b", "a", "a")) + ") -> \"" + wordAppend(new String[]{"a", "b", "b", "a", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "b", "b", "a", "c", "a", "a")) + ") -> \"" + wordAppend(new String[]{"a", "b", "b", "b", "a", "c", "a", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "b", "b", "a", "c", "a", "a", "a", "b", "a")) + ") -> \"" + wordAppend(new String[]{"a", "b", "b", "b", "a", "c", "a", "a", "a", "b", "a"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("not", "and", "or", "and", "this", "and", "or", "that", "not")) + ") -> \"" + wordAppend(new String[]{"not", "and", "or", "and", "this", "and", "or", "that", "not"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("a", "b", "c")) + ") -> \"" + wordAppend(new String[]{"a", "b", "c"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("this", "or", "that", "and", "this", "and", "that")) + ") -> \"" + wordAppend(new String[]{"this", "or", "that", "and", "this", "and", "that"}) + "\"");
		System.out.println("wordAppend(" + quoteList(Arrays.asList("xx", "xx", "yy", "xx", "zz", "yy", "zz", "xx")) + ") -> \"" + wordAppend(new String[]{"xx", "xx", "yy", "xx", "zz", "yy", "zz", "xx"}) + "\"");
		printMethod("wordMultiple");
		System.out.println("wordMultiple(" + quoteList(Arrays.asList("a", "b", "a", "c", "b")) + ") -> " + quoteMap(wordMultiple(new String[]{"a", "b", "a", "c", "b"})));
		System.out.println("wordMultiple(" + quoteList(Arrays.asList("c", "b", "a")) + ") -> " + quoteMap(wordMultiple(new String[]{"c", "b", "a"})));
		System.out.println("wordMultiple(" + quoteList(Arrays.asList("c", "c", "c", "c")) + ") -> " + quoteMap(wordMultiple(new String[]{"c", "c", "c", "c"})));
		System.out.println("wordMultiple(" + quoteList(Arrays.asList()) + ") -> " + quoteMap(wordMultiple(new String[]{})));
		System.out.println("wordMultiple(" + quoteList(Arrays.asList("this", "and", "this")) + ") -> " + quoteMap(wordMultiple(new String[]{"this", "and", "this"})));
		System.out.println("wordMultiple(" + quoteList(Arrays.asList("d", "a", "e", "d", "a", "d", "b", "b", "z", "a", "a", "b", "z", "x")) + ") -> " + quoteMap(wordMultiple(new String[]{"d", "a", "e", "d", "a", "d", "b", "b", "z", "a", "a", "b", "z", "x"})));
		printMethod("allSwap");
		System.out.println("allSwap(" + quoteList(Arrays.asList("ab", "ac")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"ab", "ac"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("ax", "bx", "ay", "by", "ai", "aj", "bx", "by")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"ax", "bx", "ay", "by", "ai", "aj", "bx", "by"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("ax", "bx", "cx", "ay", "cy", "aaa", "abb")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"ax", "bx", "cx", "ay", "cy", "aaa", "abb"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("easy", "does", "it", "every", "ice", "eaten")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"easy", "does", "it", "every", "ice", "eaten"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("list", "of", "words", "swims", "over", "lily", "water", "wait")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"list", "of", "words", "swims", "over", "lily", "water", "wait"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("4", "8", "15", "16", "23", "42")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"4", "8", "15", "16", "23", "42"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("aaa")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"aaa"}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList()) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{}))));
		System.out.println("allSwap(" + quoteList(Arrays.asList("a", "b", "c", "xx", "yy", "zz")) + ") -> " + quoteList(Arrays.asList(allSwap(new String[]{"a", "b", "c", "xx", "yy", "zz"}))));
		printMethod("firstSwap");
		System.out.println("firstSwap(" + quoteList(Arrays.asList("ab", "ac")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"ab", "ac"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("ax", "bx", "ay", "by", "ai", "aj", "bx", "by")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"ax", "bx", "ay", "by", "ai", "aj", "bx", "by"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("ax", "bx", "cx", "ay", "cy", "aaa", "abb")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"ax", "bx", "cx", "ay", "cy", "aaa", "abb"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("easy", "does", "it", "every", "ice", "eaten")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"easy", "does", "it", "every", "ice", "eaten"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("list", "of", "words", "swims", "over", "lily", "water", "wait")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"list", "of", "words", "swims", "over", "lily", "water", "wait"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("4", "8", "15", "16", "23", "42")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"4", "8", "15", "16", "23", "42"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("aaa")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"aaa"}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList()) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{}))));
		System.out.println("firstSwap(" + quoteList(Arrays.asList("a", "b", "c", "xx", "yy", "zz")) + ") -> " + quoteList(Arrays.asList(firstSwap(new String[]{"a", "b", "c", "xx", "yy", "zz"}))));
	}
}
