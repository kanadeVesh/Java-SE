package com.nit.clone;

public class Student implements Cloneable {
	
	int marks;
	Address adr;
	
	public Student(int marks,Address adr) {
		this.marks=marks;
		this.adr=adr;
	}
	
	//for shallow copy
//	public Object clone() throws CloneNotSupportedException {
//		return super.clone();
//	}
	
	public Object clone() throws CloneNotSupportedException{
		
		Student copy=(Student) super.clone();
		copy.adr=new Address(adr.city);
		return copy;
	}


	@Override
	public String toString() {
		return "Student [marks=" + marks + ", adr=" + adr.city + "]";
	}
	
	

}
