package com.nit.lab;

public class UserAgeValidator {
  public static void main(String[] args) {
	  AgeValaditor a=new AgeValaditor("-18");
	a.convertToAge();
	a.checkEligibility();
}
}

class AgeValaditor{
	private String ageInput;
	AgeValaditor(String ageInput){
		this.ageInput=ageInput;
	}
	public String getAgeInput() {
		return ageInput;
	}
	public void setAgeInput(String ageInput) {
		this.ageInput = ageInput;
	}
	
	public Integer convertToAge() {
		int age=0;
		if(Integer.parseInt(ageInput)<0 || ageInput.isEmpty()) {
			System.out.println("Invalid age");
			System.exit(0);
		}else {
			age=Integer.parseInt(ageInput);
		}
		return age;
		
	}
	public void checkEligibility() {
		if(convertToAge()>=18) {
			System.out.println("eligible");
		}else {
			System.out.println("Not eligible");
		}
	}
	
}
