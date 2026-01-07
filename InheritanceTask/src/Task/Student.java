package Task;


class Person
{
	public Person()
	{
		System.out.println("Person Object is created..");
		
	}
}


public class Student extends Person {

	public Student() {
		// TODO Auto-generated constructor stub
		System.out.println("Student Object Created..");
		
	}
	public static void main(String args[])
	{
		new Student();
		
		
	}

}
