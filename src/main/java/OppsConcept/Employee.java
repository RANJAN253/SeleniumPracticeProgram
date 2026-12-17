package OppsConcept;

public class Employee {
	
	//Varibales
	int eid;
	String ename;
	String job;
	int sal;
	
	//Methods
	void display()
	{
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee(); //object
		emp1.eid=101;
		emp1.ename="Ranjan";
		emp1.job="Manager";
		emp1.sal=50000;
		emp1.display();
		
		Employee emp2 = new Employee(); //object
		emp2.eid=101;
		emp2.ename="Suraj";
		emp2.job="Manager";
		emp2.sal=40000;
		emp2.display();

	}

}
