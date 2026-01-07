package Task;

class Vehicle{
	
	public void run()
	{
		System.out.println("Vehicle is Running..");
	}
}

public class Car extends Vehicle {
	
	public void speed()
	{
		System.out.println("Car is moving at 80 km/hr..");
	}
	
	public static void main(String args[])
	{
		Car c=new Car();
		c.run();
		c.speed();
		
	}

	
}
