abstract class Animal 
{
	public abstract void makeSound();
}

class Lion extends Animal
{
	@Override
	public void makeSound(){
		System.out.println("Lion Roars");
	}
}

class MainClass2
{
	public static void main(String[] args){
		Liom lion =new Lion();
		lion.makeSound();
	}
}
