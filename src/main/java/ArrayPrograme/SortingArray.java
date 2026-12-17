package ArrayPrograme;

import java.util.Arrays;

public class SortingArray {
	public static void main(String[] args)
	{
		int a[] = {100,300,200,400,600,500};

		System.out.println("Before sorting : "+ Arrays.toString(a));
		
		Arrays.sort(a); // Action

		System.out.println("After sorting : "+ Arrays.toString(a));
	}

}
