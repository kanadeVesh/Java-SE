class MainClass3 
{
	public static void main(String []args){
		ElectricCar c=new ElectricCar();
		c.startEngine();
		c.stopEngine();
	}
}

abstract class Vehicle
{
	public abstract void startEngine();
	public abstract void stopEngine();
}

abstract class Car extends Vehicle
{
	@Override
	public void startEngine(){
		System.out.println("Start the car using ignition button");
	}
	
	
}
class ElectricCar extends Car
{
	@Override
	public void stopEngine(){
		System.out.println("Breaks applied,Engine killed,Car stoped");
	}
}

