import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author arvindhvelrajan
 * @code This class contains all the method implementations for Functional-2 will exist.
 */
public class Functional_2 extends HelperMethods
{
	public void welcome()
	{
		System.out.println("\n\nFunctional-2 Methods");
		System.out.println("----------------\n");
	}

	/**
	 * Given a list of integers, return a list of the integers, omitting any that are less than 0.
	 *
	 * noNeg([1, -2]) → [1]
	 * noNeg([-3, -3, 3, 3]) → [3, 3]
	 * noNeg([-1, -1, -1]) → []
	 */
	public List<Integer> noNeg(List<Integer> nums)
	{
		nums.removeIf(num -> num < 0);
		return nums;
	}

	/**
	 * Given a list of non-negative integers, return a list of those numbers except omitting any that end with 9. (Note: % by 10)
	 *
	 * no9([1, 2, 19]) → [1, 2]
	 * no9([9, 19, 29, 3]) → [3]
	 * no9([1, 2, 3]) → [1, 2, 3]
	 */
	public List<Integer> no9(List<Integer> nums)
	{
		nums.removeIf(num -> num % 10 == 9);
		return nums;
	}

	/**
	 * Given a list of integers, return a list of those numbers, omitting any that are between 13 and 19 inclusive.
	 *
	 * noTeen([12, 13, 19, 20]) → [12, 20]
	 * noTeen([1, 14, 1]) → [1, 1]
	 * noTeen([15]) → []
	 */
	public List<Integer> noTeen(List<Integer> nums)
	{
		nums.removeIf(num -> (num >= 13 && num <= 19));
		return nums;
	}

	/**
	 * Given a list of strings, return a list of the strings, omitting any string that contains a "z". (Note: the str.contains(x) method returns a boolean)
	 *
	 * noZ(["aaa", "bbb", "aza"]) → ["aaa", "bbb"]
	 * noZ(["hziz", "hzello", "hi"]) → ["hi"]
	 * noZ(["hello", "howz", "are", "youz"]) → ["hello", "are"]
	 */
	public List<String> noZ(List<String> strings)
	{
		strings.removeIf(str -> str.contains("z"));
		return strings;
	}

	/**
	 * Given a list of strings, return a list of the strings, omitting any string length 4 or more.
	 *
	 * noLong(["this", "not", "too", "long"]) → ["not", "too"]
	 * noLong(["a", "bbb", "cccc"]) → ["a", "bbb"]
	 * noLong(["cccc", "cccc", "cccc"]) → []
	 */
	public List<String> noLong(List<String> strings)
	{
		strings.removeIf(str -> str.length() >= 4);
		return strings;
	}

	/**
	 * Given a list of strings, return a list of the strings, omitting any string length 3 or 4.
	 *
	 * no34(["a", "bb", "ccc"]) → ["a", "bb"]
	 * no34(["a", "bb", "ccc", "dddd"]) → ["a", "bb"]
	 * no34(["ccc", "dddd", "apple"]) → ["apple"]
	 */
	public List<String> no34(List<String> strings)
	{
		strings.removeIf(str -> str.length() == 3 || str.length() == 4);
		return strings;
	}

	/**
	 * Given a list of strings, return a list where each string has "y" added at its end, omitting any resulting strings that contain "yy" as a substring anywhere.
	 *
	 * noYY(["a", "b", "c"]) → ["ay", "by", "cy"]
	 * noYY(["a", "b", "cy"]) → ["ay", "by"]
	 * noYY(["xx", "ya", "zz"]) → ["xxy", "yay", "zzy"]
	 */
	public List<String> noYY(List<String> strings)
	{
		strings.replaceAll(str -> str + "y");
		strings.removeIf(str -> str.contains("yy"));
		return strings;
	}

	/**
	 * Given a list of non-negative integers, return a list of those numbers multiplied by 2, omitting any of the resulting numbers that end in 2.
	 *
	 * two2([1, 2, 3]) → [4, 6]
	 * two2([2, 6, 11]) → [4]
	 * two2([0]) → [0]
	 */
	public List<Integer> two2(List<Integer> nums)
	{
		nums.replaceAll(num -> num * 2);
		nums.removeIf(num -> num % 10 == 2);
		return nums;
	}

	/**
	 * Given a list of integers, return a list of those numbers squared and the product added to 10, omitting any of the resulting numbers that end in 5 or 6.
	 *
	 * square56([3, 1, 4]) → [19, 11]
	 * square56([1]) → [11]
	 * square56([2]) → [14]
	 */
	public List<Integer> square56(List<Integer> nums)
	{
		nums.replaceAll(num -> num * num + 10);
		nums.removeIf(num -> num % 10 == 5 || num % 10 == 6);
		return nums;
	}

	/**
	 * @param args an array of command-line arguments passed to the program
	 */
	public void main(String[] args)
	{
		resetCallCount();
		welcome();
		printMethod("noNeg");
		System.out.println("noNeg(" + Arrays.asList(1, -2) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(1, -2))));
		System.out.println("noNeg(" + Arrays.asList(-3, -3, 3, 3) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(-3, -3, 3, 3))));
		System.out.println("noNeg(" + Arrays.asList(-1, -1, -1) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(-1, -1, -1))));
		System.out.println("noNeg([]) -> " + noNeg(new ArrayList<>()));
		System.out.println("noNeg(" + Arrays.asList(0, 1, 2) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(0, 1, 2))));
		System.out.println("noNeg(" + Arrays.asList(3, -10, 1, -1, 4, -400) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(3, -10, 1, -1, 4, -400))));
		System.out.println("noNeg(" + Arrays.asList(-1, 3, 1, -1, -10, -100, -111, 5) + ") -> " + noNeg(new ArrayList<>(Arrays.asList(-1, 3, 1, -1, -10, -100, -111, 5))));
		printMethod("no9");
		System.out.println("no9(" + Arrays.asList(1, 2, 19) + ") -> " + no9(new ArrayList<>(Arrays.asList(1, 2, 19))));
		System.out.println("no9(" + Arrays.asList(9, 19, 29, 3) + ") -> " + no9(new ArrayList<>(Arrays.asList(9, 19, 29, 3))));
		System.out.println("no9(" + Arrays.asList(1, 2, 3) + ") -> " + no9(new ArrayList<>(Arrays.asList(1, 2, 3))));
		System.out.println("no9(" + Arrays.asList(45, 99, 90, 28, 13, 999, 0) + ") -> " + no9(new ArrayList<>(Arrays.asList(45, 99, 90, 28, 13, 999, 0))));
		System.out.println("no9([]) -> " + no9(new ArrayList<>()));
		System.out.println("no9(" + Arrays.asList(9) + ") -> " + no9(new ArrayList<>(Arrays.asList(9))));
		System.out.println("no9(" + Arrays.asList(0, 9, 0) + ") -> " + no9(new ArrayList<>(Arrays.asList(0, 9, 0))));
		printMethod("noTeen");
		System.out.println("noTeen(" + Arrays.asList(12, 13, 19, 20) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(12, 13, 19, 20))));
		System.out.println("noTeen(" + Arrays.asList(1, 14, 1) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(1, 14, 1))));
		System.out.println("noTeen(" + Arrays.asList(15) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(15))));
		System.out.println("noTeen(" + Arrays.asList(-15) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(-15))));
		System.out.println("noTeen([]) -> " + noTeen(new ArrayList<>()));
		System.out.println("noTeen(" + Arrays.asList(0, 1, 2, -3) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(0, 1, 2, -3))));
		System.out.println("noTeen(" + Arrays.asList(15, 17, 19, 21, 19) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(15, 17, 19, 21, 19))));
		System.out.println("noTeen(" + Arrays.asList(-16, 2, 15, 3, 16, 25) + ") -> " + noTeen(new ArrayList<>(Arrays.asList(-16, 2, 15, 3, 16, 25))));
		printMethod("noZ");
		System.out.println("noZ(" + quoteList(new ArrayList<>(Arrays.asList("aaa", "bbb", "aza"))) + ") -> " + quoteList(noZ(new ArrayList<>(Arrays.asList("aaa", "bbb", "aza")))));
		System.out.println("noZ(" + quoteList(new ArrayList<>(Arrays.asList("hziz", "hzello", "hi"))) + ") -> " + quoteList(noZ(new ArrayList<>(Arrays.asList("hziz", "hzello", "hi")))));
		System.out.println("noZ(" + quoteList(new ArrayList<>(Arrays.asList("hello", "howz", "are", "youz"))) + ") -> " + quoteList(noZ(new ArrayList<>(Arrays.asList("hello", "howz", "are", "youz")))));
		System.out.println("noZ(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(noZ(new ArrayList<>())));
		System.out.println("noZ(" + quoteList(new ArrayList<>(Arrays.asList(""))) + ") -> " + quoteList(noZ(new ArrayList<>(Arrays.asList("")))));
		System.out.println("noZ(" + quoteList(new ArrayList<>(Arrays.asList("x", "y", "z"))) + ") -> " + quoteList(noZ(new ArrayList<>(Arrays.asList("x", "y", "z")))));
		printMethod("noLong");
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("this", "not", "too", "long"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("this", "not", "too", "long")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("a", "bbb", "cccc"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("a", "bbb", "cccc")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("cccc", "cccc", "cccc"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("cccc", "cccc", "cccc")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(noLong(new ArrayList<>())));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList(""))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("empty", "", "empty"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("empty", "", "empty")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("a"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("a")))));
		System.out.println("noLong(" + quoteList(new ArrayList<>(Arrays.asList("aaaa", "bbb", "***", "333"))) + ") -> " + quoteList(noLong(new ArrayList<>(Arrays.asList("aaaa", "bbb", "***", "333")))));
		printMethod("no34");
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("a", "bb", "ccc"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("a", "bb", "ccc")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("a", "bb", "ccc", "dddd"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("a", "bb", "ccc", "dddd")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("ccc", "dddd", "apple"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("ccc", "dddd", "apple")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("this", "not", "too", "long"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("this", "not", "too", "long")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("a", "bbb", "cccc", "xx"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("a", "bbb", "cccc", "xx")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("dddd", "ddd", "xxxxxxx"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("dddd", "ddd", "xxxxxxx")))));
		System.out.println("no34(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(no34(new ArrayList<>())));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList(""))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("empty", "", "empty"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("empty", "", "empty")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("a"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("a")))));
		System.out.println("no34(" + quoteList(new ArrayList<>(Arrays.asList("aaaa", "bbb", "*****", "333"))) + ") -> " + quoteList(no34(new ArrayList<>(Arrays.asList("aaaa", "bbb", "*****", "333")))));
		printMethod("noYY");
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("a", "b", "c"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("a", "b", "c")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("a", "b", "cy"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("a", "b", "cy")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("xx", "ya", "zz"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("xx", "ya", "zz")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("xx", "yay", "zz"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("xx", "yay", "zz")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("yyx", "y", "zzz"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("yyx", "y", "zzz")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("hello", "there"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("hello", "there")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("ya"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("ya")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(noYY(new ArrayList<>())));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList(""))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("")))));
		System.out.println("noYY(" + quoteList(new ArrayList<>(Arrays.asList("xx", "yy", "zz"))) + ") -> " + quoteList(noYY(new ArrayList<>(Arrays.asList("xx", "yy", "zz")))));
		printMethod("two2");
		System.out.println("two2(" + Arrays.asList(1, 2, 3) + ") -> " + two2(new ArrayList<>(Arrays.asList(1, 2, 3))));
		System.out.println("two2(" + Arrays.asList(2, 6, 11) + ") -> " + two2(new ArrayList<>(Arrays.asList(2, 6, 11))));
		System.out.println("two2(" + Arrays.asList(0) + ") -> " + two2(new ArrayList<>(Arrays.asList(0))));
		System.out.println("two2([]) -> " + two2(new ArrayList<>()));
		System.out.println("two2(" + Arrays.asList(1, 11, 111, 16) + ") -> " + two2(new ArrayList<>(Arrays.asList(1, 11, 111, 16))));
		System.out.println("two2(" + Arrays.asList(2, 3, 5, 7, 11) + ") -> " + two2(new ArrayList<>(Arrays.asList(2, 3, 5, 7, 11))));
		System.out.println("two2(" + Arrays.asList(3, 1, 4, 1, 6, 99, 0) + ") -> " + two2(new ArrayList<>(Arrays.asList(3, 1, 4, 1, 6, 99, 0))));
		printMethod("square56");
		System.out.println("square56(" + Arrays.asList(3, 1, 4) + ") -> " + square56(new ArrayList<>(Arrays.asList(3, 1, 4))));
		System.out.println("square56(" + Arrays.asList(1) + ") -> " + square56(new ArrayList<>(Arrays.asList(1))));
		System.out.println("square56(" + Arrays.asList(2) + ") -> " + square56(new ArrayList<>(Arrays.asList(2))));
		System.out.println("square56(" + Arrays.asList(3) + ") -> " + square56(new ArrayList<>(Arrays.asList(3))));
		System.out.println("square56(" + Arrays.asList(4) + ") -> " + square56(new ArrayList<>(Arrays.asList(4))));
		System.out.println("square56(" + Arrays.asList(5) + ") -> " + square56(new ArrayList<>(Arrays.asList(5))));
		System.out.println("square56(" + Arrays.asList(6) + ") -> " + square56(new ArrayList<>(Arrays.asList(6))));
		System.out.println("square56(" + Arrays.asList(7) + ") -> " + square56(new ArrayList<>(Arrays.asList(7))));
		System.out.println("square56(" + Arrays.asList(1, 2, 3, 4, 5, 6, 7) + ") -> " + square56(new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7))));
		System.out.println("square56(" + Arrays.asList(3, -1, -4, 1, 5, 9) + ") -> " + square56(new ArrayList<>(Arrays.asList(3, -1, -4, 1, 5, 9))));
	}
}
