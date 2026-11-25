import java.util.List;

/**
 * @author arvindhvelrajan
 * @code This class contains all the method implementations for Functional-1 will exist.
 */
public class Functional_1 extends HelperMethods
{
	public void welcome()
	{
		System.out.println("\n\nFunctional-1 Methods\n");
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
		System.out.println("doubling([1, 2, 3]) -> " + doubling(List.of(1, 2, 3)));
		System.out.println("doubling([6, 8, 6, 8, -1]) -> " + doubling(List.of(6, 8, 6, 8, -1)));
		System.out.println("doubling([]) -> " + doubling(List.of()));
		System.out.println("doubling([5]) -> " + doubling(List.of(5)));
		System.out.println("doubling([5, 10]) -> " + doubling(List.of(5, 10)));
		System.out.println("doubling([8, -5, 7, 3, 109]) -> " + doubling(List.of(8, -5, 7, 3, 109)));
		System.out.println("doubling([6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2]) -> " + doubling(List.of(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2)));
		System.out.println("doubling([3, 1, 4, 1, 5, 9]) -> " + doubling(List.of(3, 1, 4, 1, 5, 9)));
		printMethod("square");
		System.out.println("square([1, 2, 3]) -> " + square(List.of(1, 2, 3)));
		System.out.println("square([6, 8, -6, -8, 1]) -> " + square(List.of(6, 8, -6, -8, 1)));
		System.out.println("square([]) -> " + square(List.of()));
		System.out.println("square([12]) -> " + square(List.of(12)));
		System.out.println("square([5, 10]) -> " + square(List.of(5, 10)));
		System.out.println("square([6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2]) -> " + square(List.of(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2)));
		printMethod("addStar");
		System.out.println("addStar(" + quoteList(List.of("a", "bb", "ccc")) + ") -> " + quoteList(addStar(List.of("a", "bb", "ccc"))));
		System.out.println("addStar(" + quoteList(List.of("hello", "there")) + ") -> " + quoteList(addStar(List.of("hello", "there"))));
		System.out.println("addStar(" + quoteList(List.of("*")) + ") -> " + quoteList(addStar(List.of("*"))));
		System.out.println("addStar(" + quoteList(List.of()) + ") -> " + quoteList(addStar(List.of())));
		System.out.println("addStar(" + quoteList(List.of("kittens", "and", "chocolate", "and")) + ") -> " + quoteList(addStar(List.of("kittens", "and", "chocolate", "and"))));
		System.out.println("addStar(" + quoteList(List.of("empty", "string", "")) + ") -> " + quoteList(addStar(List.of("empty", "string", ""))));
		printMethod("copies3");
		System.out.println("copies3(" + quoteList(List.of("a", "bb", "ccc")) + ") -> " + quoteList(copies3(List.of("a", "bb", "ccc"))));
		System.out.println("copies3(" + quoteList(List.of("24", "a", "")) + ") -> " + quoteList(copies3(List.of("24", "a", ""))));
		System.out.println("copies3(" + quoteList(List.of("hello", "there")) + ") -> " + quoteList(copies3(List.of("hello", "there"))));
		System.out.println("copies3(" + quoteList(List.of("no")) + ") -> " + quoteList(copies3(List.of("no"))));
		System.out.println("copies3(" + quoteList(List.of()) + ") -> " + quoteList(copies3(List.of())));
		System.out.println("copies3(" + quoteList(List.of("this", "and", "that", "and")) + ") -> " + quoteList(copies3(List.of("this", "and", "that", "and"))));
		printMethod("moreY");
		System.out.println("moreY(" + quoteList(List.of("a", "b", "c")) + ") -> " + quoteList(moreY(List.of("a", "b", "c"))));
		System.out.println("moreY(" + quoteList(List.of("hello", "there")) + ") -> " + quoteList(moreY(List.of("hello", "there"))));
		System.out.println("moreY(" + quoteList(List.of("yay")) + ") -> " + quoteList(moreY(List.of("yay"))));
		System.out.println("moreY(" + quoteList(List.of("", "a", "xx")) + ") -> " + quoteList(moreY(List.of("", "a", "xx"))));
		System.out.println("moreY(" + quoteList(List.of()) + ") -> " + quoteList(moreY(List.of())));
		System.out.println("moreY(" + quoteList(List.of("xx", "yy", "zz")) + ") -> " + quoteList(moreY(List.of("xx", "yy", "zz"))));
		printMethod("math1");
		System.out.println("math1(" + quoteList(List.of(1, 2, 3)) + ") -> " + quoteList(math1(List.of(1, 2, 3))));
		System.out.println("math1(" + quoteList(List.of(6, 8, 6, 8, 1)) + ") -> " + quoteList(math1(List.of(6, 8, 6, 8, 1))));
		System.out.println("math1(" + quoteList(List.of(10)) + ") -> " + quoteList(math1(List.of(10))));
		System.out.println("math1(" + quoteList(List.of()) + ") -> " + quoteList(math1(List.of())));
		System.out.println("math1(" + quoteList(List.of(5, 10)) + ") -> " + quoteList(math1(List.of(5, 10))));
		System.out.println("math1(" + quoteList(List.of(-1, -2, -3, -2, -1)) + ") -> " + quoteList(math1(List.of(-1, -2, -3, -2, -1))));
		System.out.println("math1(" + quoteList(List.of(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2)) + ") -> " + quoteList(math1(List.of(6, -3, 12, 23, 4, 1, 19, 11, 2, 3, 2))));
		printMethod("rightDigit");
		System.out.println("rightDigit(" + List.of(1, 22, 93) + ") -> " + rightDigit(List.of(1, 22, 93)));
		System.out.println("rightDigit(" + List.of(16, 8, 886, 8, 1) + ") -> " + rightDigit(List.of(16, 8, 886, 8, 1)));
		System.out.println("rightDigit(" + List.of(10, 0) + ") -> " + rightDigit(List.of(10, 0)));
		System.out.println("rightDigit(" + List.of() + ") -> " + rightDigit(List.of()));
		System.out.println("rightDigit(" + List.of(5, 10) + ") -> " + rightDigit(List.of(5, 10)));
		System.out.println("rightDigit(" + List.of(5, 50, 500, 5000, 5000) + ") -> " + rightDigit(List.of(5, 50, 500, 5000, 5000)));
		System.out.println("rightDigit(" + List.of(6, 23, 12, 23, 4, 1, 19, 1119, 2, 3, 2) + ") -> " + rightDigit(List.of(6, 23, 12, 23, 4, 1, 19, 1119, 2, 3, 2)));
		printMethod("lower");
		System.out.println("lower(" + quoteList(List.of("Hello", "Hi")) + ") -> " + quoteList(lower(List.of("Hello", "Hi"))));
		System.out.println("lower(" + quoteList(List.of("AAA", "BBB", "ccc")) + ") -> " + quoteList(lower(List.of("AAA", "BBB", "ccc"))));
		System.out.println("lower(" + quoteList(List.of("KitteN", "ChocolaTE")) + ") -> " + quoteList(lower(List.of("KitteN", "ChocolaTE"))));
		System.out.println("lower(" + quoteList(List.of()) + ") -> " + quoteList(lower(List.of())));
		System.out.println("lower(" + quoteList(List.of("EMPTY", "")) + ") -> " + quoteList(lower(List.of("EMPTY", ""))));
		System.out.println("lower(" + quoteList(List.of("aaX", "bYb", "Ycc", "ZZZ")) + ") -> " + quoteList(lower(List.of("aaX", "bYb", "Ycc", "ZZZ"))));
		printMethod("noX");
		System.out.println("noX(" + quoteList(List.of("ax", "bb", "cx")) + ") -> " + quoteList(noX(List.of("ax", "bb", "cx"))));
		System.out.println("noX(" + quoteList(List.of("xxax", "xbxbx", "xxcx")) + ") -> " + quoteList(noX(List.of("xxax", "xbxbx", "xxcx"))));
		System.out.println("noX(" + quoteList(List.of("x")) + ") -> " + quoteList(noX(List.of("x"))));
		System.out.println("noX(" + quoteList(List.of("")) + ") -> " + quoteList(noX(List.of(""))));
		System.out.println("noX(" + quoteList(List.of()) + ") -> " + quoteList(noX(List.of())));
		System.out.println("noX(" + quoteList(List.of("the", "taxi")) + ") -> " + quoteList(noX(List.of("the", "taxi"))));
		System.out.println("noX(" + quoteList(List.of("the", "xxtxaxixxx")) + ") -> " + quoteList(noX(List.of("the", "xxtxaxixxx"))));
		System.out.println("noX(" + quoteList(List.of("this", "is", "the", "x")) + ") -> " + quoteList(noX(List.of("this", "is", "the", "x"))));
	}
}
