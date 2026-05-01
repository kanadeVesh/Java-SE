class MainClass4 
{
	public static void main(String[] args) 
	{
		Dog dog=new Dog();
		dog.makeSound();
		Cat cat=new Cat();
		cat.makeSound();
		Lion lion=new Lion();
		lion.makeSound();
	}
}
abstract class Animal
{
	public abstract void makeSound();
}

class Dog extends Animal
{
	public void makeSound(){
		System.out.println("dog Barks");
	}
}
class Cat extends Animal
{
	public void makeSound(){
		System.out.println("Meow Meow");
	}
}
class Lion extends Animal
{
	public void makeSound(){
		System.out.println("Lion Roars");
	}
}

