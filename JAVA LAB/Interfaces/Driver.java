class Driver
{
	public static void main(String[] args) 
	{
		Car car=new Car();
		car.drive();
		car.playSong();
	}
}

abstract class Vehicle
{
	public abstract void drive();
}

interface MusicSystem
{
	public void playSong();
}

class Car extends Vehicle implements MusicSystem
{
	@Override
		public void drive(){
			System.out.println("Car drive after starting the engine");
		}
	@Override
		public void playSong(){
			System.out.println("Favourite song in list are being played");
		}
}
