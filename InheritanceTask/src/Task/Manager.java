package Task;


class Employee
{
	double Salary=50000.0;
	
}



public class Manager extends Employee
{
	double bonus=20000.0;
	
	

	public static void main(String[] args) 
	{
		Manager m=new Manager();
		System.out.println("Toatal Salary ="+(m.Salary+m.bonus));

	}

}
