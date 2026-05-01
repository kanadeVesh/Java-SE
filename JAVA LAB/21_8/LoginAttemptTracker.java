/*
5. Login Attempt Tracker
A website limits login attempts to 3 tries.
If you implement the login() function with a local counter, will the restriction work? Why or why not?
How can a static variable help implement this feature correctly?
*/

class LoginAttemptTracker{
static int count=0;

public static void login(int enteredPassword){
	int correctPw=12367;
	
	if(enteredPassword==correctPw){
		System.out.println("Login successful");
	}else{
		count++;
		System.out.println("Wrong Password");
	}
	
	if(count>=3){
		System.out.println("3 attempts completed try again sometime");
		return;
	}
}

public static void main(String []args){
	login(12367);
	
	
}
}