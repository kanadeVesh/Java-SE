package com.nit.streamAPI;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Test {
public static void main(String[] args) throws IOException, ClassNotFoundException {
	Person p=new Person("Yash",20);
	
//	FileOutputStream fos=new FileOutputStream("Person.txt");
//	ObjectOutputStream oos=new ObjectOutputStream(fos);
//	System.out.println("file created");
//	oos.writeObject(p);
//	oos.close();
	FileInputStream fip=new FileInputStream("Person.txt");
	ObjectInputStream oip=new ObjectInputStream(fip);
	
	Person p1=(Person)oip.readObject();
	oip.close();
	System.out.println(p1.name+"  "+p1.age);
}
}


class Person implements Serializable{
	String name;
	int age;
	
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
}
