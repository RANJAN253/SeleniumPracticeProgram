package StringPractice;

public class StringBufferStringBuilder {
	
	public static void main(String[]args)
	{
		// String - immutable
		String s = "welcome";
		s.concat("to java");
		System.out.println(s); // welcome //  immutable , cannot change original value of 
		
		//StringBuffer  - mutable
		
		StringBuffer sc = new StringBuffer("welcome");
		sc.append(" to java");
		System.out.println(sc);  // welcome to java
		
		
		//StringBuilder - mutable
		
		StringBuilder sb = new StringBuilder("welcome");
		sb.append(" to java");
		System.out.println(sb);  // welcome to java
		

	

	}

}
