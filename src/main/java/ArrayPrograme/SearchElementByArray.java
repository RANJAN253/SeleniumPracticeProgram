package ArrayPrograme;

public class SearchElementByArray {
	
	public static void main(String[] args)
	{
		int a[] = {10,20,30,40,50,80};
		int search_element=30;
		boolean status=false;  // false -  not found  true - found
		
		
		
		for(int i=0; i< a.length; i++)
		{
			//System.out.println("Total element  : "+ a[i]);
			
			if(a[i]==search_element)
			{
				System.out.println("Element Found");
				status=true;
				break;
			}
			
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}
		
		
	}
	

}
