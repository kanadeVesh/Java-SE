class MainClass7 
{
	public static void main(String[] args) 
	{
		Instagram instagram =new Instagram();
		instagram.login("abc",123);
		instagram.logout();
	}
}

interface App
{
	void login(String name,int password);
	void logout();
	
}

abstract class SocialMediaApp implements App
{
	@Override
	public void login(String name,int password){
		System.out.println("Login successful");
	}
	
}

class Instagram extends SocialMediaApp
{
	@Override
	public void logout(){
		System.out.println("Logout successful");
	}
}
