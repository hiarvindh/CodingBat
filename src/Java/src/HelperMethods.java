
import java.util.List;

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
}
