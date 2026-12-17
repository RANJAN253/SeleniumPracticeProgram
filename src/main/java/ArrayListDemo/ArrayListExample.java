package ArrayListDemo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
public class ArrayListExample {

	public static void main(String[] args) {
		
		// Declaration  Array list is a class
		ArrayList mylist = new ArrayList(); // 1st declaration
		//List mylist = new ArrayList();       2nd declaration
		//ArrayList <String>mylist = new ArrayList<String>();
		//Adding data into ArrayList
		
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add("A");
		mylist.add("true");
		mylist.add(100);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		// Size of arraylist
		System.out.println("Size of an array list: "+ mylist.size());
		//printinng Arraylist
		System.out.println("Printing data from arraylist :"+ mylist); //[100, 10.5, Welcome, A, true, 100, 100, null, null]
		
		// Remove element from arraylist
		mylist.remove(6);
		System.out.println("After Removing Printing data from arraylist :"+ mylist);
		
		// insert element in the arrayList
		mylist.add(2,"Java");
		System.out.println("Ater Insertion :"+ mylist);
		
		// Modify element in the arrayList(modify/replace/change)
		mylist.set(2,"Python");
		System.out.println("Ater Modify :"+ mylist); //[100, 10.5, Python, Welcome, A, true, 100, null, null]
		
		// Access specific element from arraylist
		
		System.out.println("Ater Modify :"+mylist.get(3));  // Welcome
		
		//Reading all the elements from arraylist
		//using normal for loop
		
		/*
		 * for(int i=0; i<=mylist.size()-1; i++) { System.out.println(mylist.get(i)); }
		 */
		
		/*// using for..each loop
		for(Object x:mylist)
		{
			System.out.println(x);
		}  
		*/
		
		//using iterator yes I is  Iterator is  a mothod / Iterator type of method return
		Iterator <Object> it=mylist.iterator();
		
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		// checking arraylist is emplty or not
		System.out.println("is arraylist empty ?"+ mylist.isEmpty());
		
		
		// remove all the elements from array list  
		ArrayList mylist2 = new ArrayList();
		mylist2.add(100);
		mylist2.add("welcome");
		
		
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements :" + mylist);
		
		// remove all the element/clear
		mylist.clear();
		System.out.println("is arraylist empty?"+ mylist.isEmpty()); //true
		
		
				
		
		
	} 

}
