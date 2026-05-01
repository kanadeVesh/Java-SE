class MainClass1 
{
	public static void main(String []args){
		Car car=new Car();
		car.startEngine();
	}
}

abstract class Vehicle
{
	public abstract void startEngine();
}

class Car extends Vehicle
{
	@Override
	public void startEngine(){
		System.out.println("Engine Start");
	}
}

