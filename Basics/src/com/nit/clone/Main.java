package com.nit.clone;

public class Main {
public static void main(String[] args) {
    Address adr=new Address("Mumbai");
    Student s1=new Student(10,adr);
    
    System.out.println(s1+"before modification");
    
    try {
		Student s2= (Student)s1.clone();
		System.out.println(s2+"befor modification");
		s2.adr.city="pune";
		 System.out.println(s1+"after s2 change");
		System.out.println(s2);
	} catch (CloneNotSupportedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
   
    
    
    
}
}
