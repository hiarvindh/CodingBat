
import java.util.List;
import java.util.Map;

/**
 * @author arvindhvelrajan
 * @code This class includes all the helper methods.
 */
public class HelperMethods
{
	private static int count = 0;

	public static void resetCallCount()
	{
		count = 0;
	}

	public static void printMethod(String methodName)
	{
		if(count > 0)
		{
			System.out.println();
			System.out.println();
		}
		System.out.println("Method Name: " + methodName + "()\n");
		count++;
	}

	public static String quoteList(List<?> list)
	{
		StringBuilder sb = new StringBuilder("[");
		for(int i = 0; i < list.size(); i++)
		{
			if(i > 0)
			{
				sb.append(", ");
			}
			sb.append("\"").append(list.get(i)).append("\"");
		}
		return sb.append("]").toString();
	}

	public static String quoteMap(Map<String, ?> map)
	{
		StringBuilder sb = new StringBuilder("{");
		boolean first = true;
		for(Map.Entry<String, ?> e : map.entrySet())
		{
			if(!first)
			{
				sb.append(", ");
			}
			first = false;
			Object v = e.getValue();
			sb.append("\"").append(e.getKey()).append("\": ");
			sb.append(v instanceof String ? "\"" + v + "\"" : v.toString());
		}
		return sb.append("}").toString();
	}

	public static String quoteArray(String[] array)
	{
		StringBuilder buff = new StringBuilder();
		buff.append("[");
		for(int i = 0; i < array.length; i++)
		{
			buff.append("\"").append(array[i]).append("\"");
			if(i !=  array.length - 1)
			{
				buff.append(", ");
			}
		}
		buff.append("]");
		return buff.toString();
	}

	/**
	 * Warmup_1.java Helper Methods
	 */
	public boolean isTeen(int a)
	{
		return a >= 13 && a <= 19;
	}
	public boolean inRange(int a, int b, int c)
	{
		return b <= a && a <= c;
	}
}
