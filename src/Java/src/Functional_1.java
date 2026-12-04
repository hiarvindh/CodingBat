import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author arvindhvelrajan
 * @code This class contains all the method implementations for Functional-1 will exist.
 */
public class Functional_1 extends HelperMethods
{
	public void welcome()
	{
		System.out.println("\n\nFunctional-1 Methods");
		System.out.println("----------------\n");
	}

	/**
	 * Given a list of integers, return a list where each integer is multiplied by 2.
	 *
	 * doubling([1, 2, 3]) → [2, 4, 6]
	 * doubling([6, 8, 6, 8, -1]) → [12, 16, 12, 16, -2]
	 * doubling([]) → []
	 */
	public List<Integer> doubling(List<Integer> nums)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of integers, return a list where each integer is multiplied with itself.
	 *
	 * square([1, 2, 3]) → [1, 4, 9]
	 * square([6, 8, -6, -8, 1]) → [36, 64, 36, 64, 1]
	 * square([]) → []
	 */
	public List<Integer> square(List<Integer> nums)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of strings, return a list where each string has "*" added at its end.
	 *
	 * addStar(["a", "bb", "ccc"]) → ["a*", "bb*", "ccc*"]
	 * addStar(["hello", "there"]) → ["hello*", "there*"]
	 * addStar(["*"]) → ["**"]
	 */
	public List<String> addStar(List<String> strings)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of strings, return a list where each string is replaced by 3 copies of the string concatenated together.
	 *
	 * copies3(["a", "bb", "ccc"]) → ["aaa", "bbbbbb", "ccccccccc"]
	 * copies3(["24", "a", ""]) → ["242424", "aaa", ""]
	 * copies3(["hello", "there"]) → ["hellohellohello", "theretherethere"]
	 */
	public List<String> copies3(List<String> strings)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of strings, return a list where each string has "y" added at its start and end.
	 *
	 * moreY(["a", "b", "c"]) → ["yay", "yby", "ycy"]
	 * moreY(["hello", "there"]) → ["yhelloy", "ytherey"]
	 * moreY(["yay"]) → ["yyayy"]
	 */
	public List<String> moreY(List<String> strings)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of integers, return a list where each integer is added to 1 and the result is multiplied by 10.
	 *
	 * math1([1, 2, 3]) → [20, 30, 40]
	 * math1([6, 8, 6, 8, 1]) → [70, 90, 70, 90, 20]
	 * math1([10]) → [110]
	 */
	public List<Integer> math1(List<Integer> nums)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of non-negative integers, return an integer list of the rightmost digits. (Note: use %)
	 *
	 * rightDigit([1, 22, 93]) → [1, 2, 3]
	 * rightDigit([16, 8, 886, 8, 1]) → [6, 8, 6, 8, 1]
	 * rightDigit([10, 0]) → [0, 0]
	 */
	public List<Integer> rightDigit(List<Integer> nums)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of strings, return a list where each string is converted to lower case (Note: String toLowerCase() method).
	 *
	 * lower(["Hello", "Hi"]) → ["hello", "hi"]
	 * lower(["AAA", "BBB", "ccc"]) → ["aaa", "bbb", "ccc"]
	 * lower(["KitteN", "ChocolaTE"]) → ["kitten", "chocolate"]
	 */
	public List<String> lower(List<String> strings)
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	/**
	 * Given a list of strings, return a list where each string has all its "x" removed.
	 *
	 * noX(["ax", "bb", "cx"]) → ["a", "bb", "c"]
	 * noX(["xxax", "xbxbx", "xxcx"]) → ["a", "bb", "c"]
	 * noX(["x"]) → [""]
	 */
	public List<String> noX(List<String> strings)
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
		printMethod("doubling");
		System.out.println("doubling([1, 2, 3]) -> " + doubling(new ArrayList<>(Arrays.asList(1, 2, 3))));
		System.out.println("doubling([6, 8, 6, 8, -1]) -> " + doubling(new ArrayList<>(Arrays.asList(6, 8, 6, 8, -1))));
		System.out.println("doubling([]) -> " + doubling(new ArrayList<>()));
		System.out.println("doubling([5]) -> " + doubling(new ArrayList<>(Arrays.asList(5))));
		System.out.println("doubling([5, 10]) -> " + doubling(new ArrayList<>(Arrays.asList(5, 10))));
		System.out.println("doubling([8, -5, 7, 3, 109]) -> " + doubling(new ArrayList<>(Arrays.asList(8, -5, 7, 3, 109))));
		System.out.println("doubling([6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2]) -> " + doubling(new ArrayList<>(Arrays.asList(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2))));
		System.out.println("doubling([3, 1, 4, 1, 5, 9]) -> " + doubling(new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9))));
		printMethod("square");
		System.out.println("square([1, 2, 3]) -> " + square(new ArrayList<>(Arrays.asList(1, 2, 3))));
		System.out.println("square([6, 8, -6, -8, 1]) -> " + square(new ArrayList<>(Arrays.asList(6, 8, -6, -8, 1))));
		System.out.println("square([]) -> " + square(new ArrayList<>()));
		System.out.println("square([12]) -> " + square(new ArrayList<>(Arrays.asList(12))));
		System.out.println("square([5, 10]) -> " + square(new ArrayList<>(Arrays.asList(5, 10))));
		System.out.println("square([6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2]) -> " + square(new ArrayList<>(Arrays.asList(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2))));
		printMethod("addStar");
		System.out.println("addStar(" + quoteList(new ArrayList<>(Arrays.asList("a", "bb", "ccc"))) + ") -> " + quoteList(addStar(new ArrayList<>(Arrays.asList("a", "bb", "ccc")))));
		System.out.println("addStar(" + quoteList(new ArrayList<>(Arrays.asList("hello", "there"))) + ") -> " + quoteList(addStar(new ArrayList<>(Arrays.asList("hello", "there")))));
		System.out.println("addStar(" + quoteList(new ArrayList<>(Arrays.asList("*"))) + ") -> " + quoteList(addStar(new ArrayList<>(Arrays.asList("*")))));
		System.out.println("addStar(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(addStar(new ArrayList<>())));
		System.out.println("addStar(" + quoteList(new ArrayList<>(Arrays.asList("kittens", "and", "chocolate", "and"))) + ") -> " + quoteList(addStar(new ArrayList<>(Arrays.asList("kittens", "and", "chocolate", "and")))));
		System.out.println("addStar(" + quoteList(new ArrayList<>(Arrays.asList("empty", "string", ""))) + ") -> " + quoteList(addStar(new ArrayList<>(Arrays.asList("empty", "string", "")))));
		printMethod("copies3");
		System.out.println("copies3(" + quoteList(new ArrayList<>(Arrays.asList("a", "bb", "ccc"))) + ") -> " + quoteList(copies3(new ArrayList<>(Arrays.asList("a", "bb", "ccc")))));
		System.out.println("copies3(" + quoteList(new ArrayList<>(Arrays.asList("24", "a", ""))) + ") -> " + quoteList(copies3(new ArrayList<>(Arrays.asList("24", "a", "")))));
		System.out.println("copies3(" + quoteList(new ArrayList<>(Arrays.asList("hello", "there"))) + ") -> " + quoteList(copies3(new ArrayList<>(Arrays.asList("hello", "there")))));
		System.out.println("copies3(" + quoteList(new ArrayList<>(Arrays.asList("no"))) + ") -> " + quoteList(copies3(new ArrayList<>(Arrays.asList("no")))));
		System.out.println("copies3(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(copies3(new ArrayList<>())));
		System.out.println("copies3(" + quoteList(new ArrayList<>(Arrays.asList("this", "and", "that", "and"))) + ") -> " + quoteList(copies3(new ArrayList<>(Arrays.asList("this", "and", "that", "and")))));
		printMethod("moreY");
		System.out.println("moreY(" + quoteList(new ArrayList<>(Arrays.asList("a", "b", "c"))) + ") -> " + quoteList(moreY(new ArrayList<>(Arrays.asList("a", "b", "c")))));
		System.out.println("moreY(" + quoteList(new ArrayList<>(Arrays.asList("hello", "there"))) + ") -> " + quoteList(moreY(new ArrayList<>(Arrays.asList("hello", "there")))));
		System.out.println("moreY(" + quoteList(new ArrayList<>(Arrays.asList("yay"))) + ") -> " + quoteList(moreY(new ArrayList<>(Arrays.asList("yay")))));
		System.out.println("moreY(" + quoteList(new ArrayList<>(Arrays.asList("", "a", "xx"))) + ") -> " + quoteList(moreY(new ArrayList<>(Arrays.asList("", "a", "xx")))));
		System.out.println("moreY(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(moreY(new ArrayList<>())));
		System.out.println("moreY(" + quoteList(new ArrayList<>(Arrays.asList("xx", "yy", "zz"))) + ") -> " + quoteList(moreY(new ArrayList<>(Arrays.asList("xx", "yy", "zz")))));
		printMethod("math1");
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(1, 2, 3))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(1, 2, 3)))));
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(6, 8, 6, 8, 1))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(6, 8, 6, 8, 1)))));
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(10))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(10)))));
		System.out.println("math1(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(math1(new ArrayList<>())));
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(5, 10))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(5, 10)))));
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(-1, -2, -3, -2, -1))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(-1, -2, -3, -2, -1)))));
		System.out.println("math1(" + quoteList(new ArrayList<>(Arrays.asList(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2))) + ") -> " + quoteList(math1(new ArrayList<>(Arrays.asList(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2)))));
		printMethod("rightDigit");
		System.out.println("rightDigit(" + Arrays.asList(1, 22, 93) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(1, 22, 93))));
		System.out.println("rightDigit(" + Arrays.asList(16, 8, 886, 8, 1) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(16, 8, 886, 8, 1))));
		System.out.println("rightDigit(" + Arrays.asList(10, 0) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(10, 0))));
		System.out.println("rightDigit(" + Arrays.asList() + ") -> " + rightDigit(new ArrayList<>()));
		System.out.println("rightDigit(" + Arrays.asList(5, 10) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(5, 10))));
		System.out.println("rightDigit(" + Arrays.asList(5, 50, 500, 5000, 5000) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(5, 50, 500, 5000, 5000))));
		System.out.println("rightDigit(" + Arrays.asList(6, 23, 12, 23, 4, 1, 19, 1119, 2, 3, 2) + ") -> " + rightDigit(new ArrayList<>(Arrays.asList(6, 23, 12, 23, 4, 1, 19, 1119, 2, 3, 2))));
		printMethod("lower");
		System.out.println("lower(" + quoteList(new ArrayList<>(Arrays.asList("Hello", "Hi"))) + ") -> " + quoteList(lower(new ArrayList<>(Arrays.asList("Hello", "Hi")))));
		System.out.println("lower(" + quoteList(new ArrayList<>(Arrays.asList("AAA", "BBB", "ccc"))) + ") -> " + quoteList(lower(new ArrayList<>(Arrays.asList("AAA", "BBB", "ccc")))));
		System.out.println("lower(" + quoteList(new ArrayList<>(Arrays.asList("KitteN", "ChocolaTE"))) + ") -> " + quoteList(lower(new ArrayList<>(Arrays.asList("KitteN", "ChocolaTE")))));
		System.out.println("lower(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(lower(new ArrayList<>())));
		System.out.println("lower(" + quoteList(new ArrayList<>(Arrays.asList("EMPTY", ""))) + ") -> " + quoteList(lower(new ArrayList<>(Arrays.asList("EMPTY", "")))));
		System.out.println("lower(" + quoteList(new ArrayList<>(Arrays.asList("aaX", "bYb", "Ycc", "ZZZ"))) + ") -> " + quoteList(lower(new ArrayList<>(Arrays.asList("aaX", "bYb", "Ycc", "ZZZ")))));
		printMethod("noX");
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("ax", "bb", "cx"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("ax", "bb", "cx")))));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("xxax", "xbxbx", "xxcx"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("xxax", "xbxbx", "xxcx")))));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("x"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("x")))));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList(""))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("")))));
		System.out.println("noX(" + quoteList(new ArrayList<>()) + ") -> " + quoteList(noX(new ArrayList<>())));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("the", "taxi"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("the", "taxi")))));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("the", "xxtxaxixxx"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("the", "xxtxaxixxx")))));
		System.out.println("noX(" + quoteList(new ArrayList<>(Arrays.asList("this", "is", "the", "x"))) + ") -> " + quoteList(noX(new ArrayList<>(Arrays.asList("this", "is", "the", "x")))));
	}
}
