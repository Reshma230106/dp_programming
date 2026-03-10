class Vehicle
{
	void display()
	{
		System.out.println("Vehicle is driving");
	}
}
class Car extends Vehicle
{
	void display1()
	{
		System.out.println("Start the Car");
	}
}
class Bike extends Vehicle
{
	void display2()
	{
		System.out.println("Start the Bike");
	}
}
public class TestMethod6.
{
	public static void main(String[] args)
	{
		Vehicle v=new Vehicle();
		System.out.println("This is a Vehicle method...!");
		v.display();
		Car c=new Car();
		System.out.println("This is a Car method...!");
		c.display1();
		c.display();
		Bike b=new Bike();
		System.out.println("This is a Bike method...!");
		b.display2();
		b.display();
	}
}