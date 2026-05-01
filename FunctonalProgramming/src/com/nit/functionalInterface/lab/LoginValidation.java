package com.nit.functionalInterface.lab;

import java.util.function.Predicate;

public class LoginValidation {
public static void main(String[] args) {
	 User u1=new User("shreyashgmail.com","shreyash#@123") ;
	 
	 Predicate <User> p=(u)-> u.getEmail().contains("@") && u.getPassword().length()>=8;
	 
	 if(p.test(u1)==true) System.out.println("Login Successfully");
	 else System.out.println("Login fail");
}
}

class User{
	private String email;
	private String password;
	
	User(String email,String password){
		this.email=email;
		this.password=password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
}
