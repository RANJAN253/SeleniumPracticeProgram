package StringPractice;

import java.util.Arrays;

public class Mutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// immutable -  we can change
		//immutable - wa can not change
		
		// mutable - can change
		
		int a[] = {20,30,10,40,50,30};
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		
		// immutable -
		String s = new String("welcome");
		System.out.println(s);
		
		s.concat("to Java ");
		
		System.out.println(s);

	}

}
