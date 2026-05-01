package com.nit.inputStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class OisTest {
public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
	ObjectInputStream ois=new ObjectInputStream(new FileInputStream("Student.txt"));
	
	Student s=(Student)ois.readObject();
	System.out.println(s.toString());
	
}
}
