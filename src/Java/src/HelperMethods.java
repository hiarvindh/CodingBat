/**
 * @author arvindhvelrajan
 * @code This class includes all the helper methods.
 */
public class HelperMethods
{
	private int count = 0;

	public void resetCallCount()
	{
		this.count = 0;
	}
	public void printMethod(String methodName)
	{
		if(count > 0)
		{
			System.out.println();
			System.out.println();
		}
		System.out.println("Method Name: " + methodName + "()\n");
		count++;
	}
}
