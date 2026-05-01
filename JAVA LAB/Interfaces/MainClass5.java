class MainClass5
{
	public static void main(String[] args) 
	{
		Manager manager=new Manager();
		manager.work();
	}
}

interface Employee
{
	void work();
}

class Manager implements Employee
{
	public void work(){
		System.out.println("Manager is working");
	}
}
