class MainClass6 
{
	public static void main(String[] args) 
	{
		Facebook f=new Facebook();
		f.login("Shreyash",1234);
		f.post();
		f.logout();
		System.out.println("----------------------------------------------");
		Instagram i=new Instagram();
		i.login("Shreyash",1234);
		i.post();
		i.logout();
		System.out.println("----------------------------------------------");
	    X x=new X();
		x.login("Shreyash",1234);
		x.post();
		x.logout();
		
	}
}

interface App
{
	void login(String name,int password);
	void logout();
	void post();
}

class Facebook implements App
{
	@Override
	public void login(String name,int password){
		System.out.println("Login successful");
	}
	@Override
	public void logout(){
		System.out.println("Logout successful");
	}
	@Override
	public void post(){
		System.out.println("new post uploaded on FB");
	}
}

class Instagram implements App
{
	@Override
	public void login(String name,int password){
		System.out.println(" Insta Login successful");
	}
	@Override
	public void logout(){
		System.out.println("Logout successful");
	}
	@Override
	public void post(){
		System.out.println("new post uploaded On Instagram");
	}
}
class X implements App
{
	@Override
	public void login(String name,int password){
		System.out.println("x Login successful");
	}
	@Override
	public void logout(){
		System.out.println("Logout successful");
	}
	@Override
	public void post(){
		System.out.println("new Tweet");
	}
}