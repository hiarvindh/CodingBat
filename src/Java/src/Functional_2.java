import java.util.List;

/**
 * @author arvindhvelrajan
 * @code This class contains all the method implementations for Functional-2 will exist.
 */
public class Functional_2 extends HelperMethods
{
	public void welcome()
	{
		System.out.println("\n\nFunctional-2 Methods\n");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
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
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * @param args an array of command-line arguments passed to the program
	 */
	public void main(String[] args)
	{
		resetCallCount();
		welcome();
		printMethod("noNeg");
		System.out.println("noNeg(" + List.of(1, -2) + ") -> " + noNeg(List.of(1, -2)));
		System.out.println("noNeg(" + List.of(-3, -3, 3, 3) + ") -> " + noNeg(List.of(-3, -3, 3, 3)));
		System.out.println("noNeg(" + List.of(-1, -1, -1) + ") -> " + noNeg(List.of(-1, -1, -1)));
		System.out.println("noNeg(" + List.of() + ") -> " + noNeg(List.of()));
		System.out.println("noNeg(" + List.of(0, 1, 2) + ") -> " + noNeg(List.of(0, 1, 2)));
		System.out.println("noNeg(" + List.of(3, -10, 1, -1, 4, -400) + ") -> " + noNeg(List.of(3, -10, 1, -1, 4, -400)));
		System.out.println("noNeg(" + List.of(-1, 3, 1, -1, -10, -100, -111, 5) + ") -> " + noNeg(List.of(-1, 3, 1, -1, -10, -100, -111, 5)));
		printMethod("no9");
		System.out.println("no9(" + List.of(1, 2, 19) + ") -> " + no9(List.of(1, 2, 19)));
		System.out.println("no9(" + List.of(9, 19, 29, 3) + ") -> " + no9(List.of(9, 19, 29, 3)));
		System.out.println("no9(" + List.of(1, 2, 3) + ") -> " + no9(List.of(1, 2, 3)));
		System.out.println("no9(" + List.of(45, 99, 90, 28, 13, 999, 0) + ") -> " + no9(List.of(45, 99, 90, 28, 13, 999, 0)));
		System.out.println("no9(" + List.of() + ") -> " + no9(List.of()));
		System.out.println("no9(" + List.of(9) + ") -> " + no9(List.of(9)));
		System.out.println("no9(" + List.of(0, 9, 0) + ") -> " + no9(List.of(0, 9, 0)));
		printMethod("noTeen");
		System.out.println("noTeen(" + List.of(12, 13, 19, 20) + ") -> " + noTeen(List.of(12, 13, 19, 20)));
		System.out.println("noTeen(" + List.of(1, 14, 1) + ") -> " + noTeen(List.of(1, 14, 1)));
		System.out.println("noTeen(" + List.of(15) + ") -> " + noTeen(List.of(15)));
		System.out.println("noTeen(" + List.of(-15) + ") -> " + noTeen(List.of(-15)));
		System.out.println("noTeen(" + List.of() + ") -> " + noTeen(List.of()));
		System.out.println("noTeen(" + List.of(0, 1, 2, -3) + ") -> " + noTeen(List.of(0, 1, 2, -3)));
		System.out.println("noTeen(" + List.of(15, 17, 19, 21, 19) + ") -> " + noTeen(List.of(15, 17, 19, 21, 19)));
		System.out.println("noTeen(" + List.of(-16, 2, 15, 3, 16, 25) + ") -> " + noTeen(List.of(-16, 2, 15, 3, 16, 25)));
		printMethod("noZ");
		System.out.println("noZ(" + quoteList(List.of("aaa", "bbb", "aza")) + ") -> " + quoteList(noZ(List.of("aaa", "bbb", "aza"))));
		System.out.println("noZ(" + quoteList(List.of("hziz", "hzello", "hi")) + ") -> " + quoteList(noZ(List.of("hziz", "hzello", "hi"))));
		System.out.println("noZ(" + quoteList(List.of("hello", "howz", "are", "youz")) + ") -> " + quoteList(noZ(List.of("hello", "howz", "are", "youz"))));
		System.out.println("noZ(" + quoteList(List.of()) + ") -> " + quoteList(noZ(List.of())));
		System.out.println("noZ(" + quoteList(List.of("")) + ") -> " + quoteList(noZ(List.of(""))));
		System.out.println("noZ(" + quoteList(List.of("x", "y", "z")) + ") -> " + quoteList(noZ(List.of("x", "y", "z"))));
		printMethod("noLong");
		System.out.println("noLong(" + quoteList(List.of("this", "not", "too", "long")) + ") -> " + quoteList(noLong(List.of("this", "not", "too", "long"))));
		System.out.println("noLong(" + quoteList(List.of("a", "bbb", "cccc")) + ") -> " + quoteList(noLong(List.of("a", "bbb", "cccc"))));
		System.out.println("noLong(" + quoteList(List.of("cccc", "cccc", "cccc")) + ") -> " + quoteList(noLong(List.of("cccc", "cccc", "cccc"))));
		System.out.println("noLong(" + quoteList(List.of()) + ") -> " + quoteList(noLong(List.of())));
		System.out.println("noLong(" + quoteList(List.of("")) + ") -> " + quoteList(noLong(List.of(""))));
		System.out.println("noLong(" + quoteList(List.of("empty", "", "empty")) + ") -> " + quoteList(noLong(List.of("empty", "", "empty"))));
		System.out.println("noLong(" + quoteList(List.of("a")) + ") -> " + quoteList(noLong(List.of("a"))));
		System.out.println("noLong(" + quoteList(List.of("aaaa", "bbb", "***", "333")) + ") -> " + quoteList(noLong(List.of("aaaa", "bbb", "***", "333"))));
		printMethod("no34");
		System.out.println("no34(" + quoteList(List.of("a", "bb", "ccc")) + ") -> " + quoteList(no34(List.of("a", "bb", "ccc"))));
		System.out.println("no34(" + quoteList(List.of("a", "bb", "ccc", "dddd")) + ") -> " + quoteList(no34(List.of("a", "bb", "ccc", "dddd"))));
		System.out.println("no34(" + quoteList(List.of("ccc", "dddd", "apple")) + ") -> " + quoteList(no34(List.of("ccc", "dddd", "apple"))));
		System.out.println("no34(" + quoteList(List.of("this", "not", "too", "long")) + ") -> " + quoteList(no34(List.of("this", "not", "too", "long"))));
		System.out.println("no34(" + quoteList(List.of("a", "bbb", "cccc", "xx")) + ") -> " + quoteList(no34(List.of("a", "bbb", "cccc", "xx"))));
		System.out.println("no34(" + quoteList(List.of("dddd", "ddd", "xxxxxxx")) + ") -> " + quoteList(no34(List.of("dddd", "ddd", "xxxxxxx"))));
		System.out.println("no34(" + quoteList(List.of()) + ") -> " + quoteList(no34(List.of())));
		System.out.println("no34(" + quoteList(List.of("")) + ") -> " + quoteList(no34(List.of(""))));
		System.out.println("no34(" + quoteList(List.of("empty", "", "empty")) + ") -> " + quoteList(no34(List.of("empty", "", "empty"))));
		System.out.println("no34(" + quoteList(List.of("a")) + ") -> " + quoteList(no34(List.of("a"))));
		System.out.println("no34(" + quoteList(List.of("aaaa", "bbb", "*****", "333")) + ") -> " + quoteList(no34(List.of("aaaa", "bbb", "*****", "333"))));
		printMethod("noYY");
		System.out.println("noYY(" + quoteList(List.of("a", "b", "c")) + ") -> " + quoteList(noYY(List.of("a", "b", "c"))));
		System.out.println("noYY(" + quoteList(List.of("a", "b", "cy")) + ") -> " + quoteList(noYY(List.of("a", "b", "cy"))));
		System.out.println("noYY(" + quoteList(List.of("xx", "ya", "zz")) + ") -> " + quoteList(noYY(List.of("xx", "ya", "zz"))));
		System.out.println("noYY(" + quoteList(List.of("xx", "yay", "zz")) + ") -> " + quoteList(noYY(List.of("xx", "yay", "zz"))));
		System.out.println("noYY(" + quoteList(List.of("yyx", "y", "zzz")) + ") -> " + quoteList(noYY(List.of("yyx", "y", "zzz"))));
		System.out.println("noYY(" + quoteList(List.of("hello", "there")) + ") -> " + quoteList(noYY(List.of("hello", "there"))));
		System.out.println("noYY(" + quoteList(List.of("ya")) + ") -> " + quoteList(noYY(List.of("ya"))));
		System.out.println("noYY(" + quoteList(List.of()) + ") -> " + quoteList(noYY(List.of())));
		System.out.println("noYY(" + quoteList(List.of("")) + ") -> " + quoteList(noYY(List.of(""))));
		System.out.println("noYY(" + quoteList(List.of("xx", "yy", "zz")) + ") -> " + quoteList(noYY(List.of("xx", "yy", "zz"))));
		printMethod("two2");
		System.out.println("two2(" + List.of(1, 2, 3) + ") -> " + two2(List.of(1, 2, 3)));
		System.out.println("two2(" + List.of(2, 6, 11) + ") -> " + two2(List.of(2, 6, 11)));
		System.out.println("two2(" + List.of(0) + ") -> " + two2(List.of(0)));
		System.out.println("two2(" + List.of() + ") -> " + two2(List.of()));
		System.out.println("two2(" + List.of(1, 11, 111, 16) + ") -> " + two2(List.of(1, 11, 111, 16)));
		System.out.println("two2(" + List.of(2, 3, 5, 7, 11) + ") -> " + two2(List.of(2, 3, 5, 7, 11)));
		System.out.println("two2(" + List.of(3, 1, 4, 1, 6, 99, 0) + ") -> " + two2(List.of(3, 1, 4, 1, 6, 99, 0)));
		printMethod("square56");
		System.out.println("square56(" + List.of(3, 1, 4) + ") -> " + square56(List.of(3, 1, 4)));
		System.out.println("square56(" + List.of(1) + ") -> " + square56(List.of(1)));
		System.out.println("square56(" + List.of(2) + ") -> " + square56(List.of(2)));
		System.out.println("square56(" + List.of(3) + ") -> " + square56(List.of(3)));
		System.out.println("square56(" + List.of(4) + ") -> " + square56(List.of(4)));
		System.out.println("square56(" + List.of(5) + ") -> " + square56(List.of(5)));
		System.out.println("square56(" + List.of(6) + ") -> " + square56(List.of(6)));
		System.out.println("square56(" + List.of(7) + ") -> " + square56(List.of(7)));
		System.out.println("square56(" + List.of(1, 2, 3, 4, 5, 6, 7) + ") -> " + square56(List.of(1, 2, 3, 4, 5, 6, 7)));
		System.out.println("square56(" + List.of(3, -1, -4, 1, 5, 9) + ") -> " + square56(List.of(3, -1, -4, 1, 5, 9)));
	}
}
