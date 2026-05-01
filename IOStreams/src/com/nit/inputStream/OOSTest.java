package com.nit.inputStream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class OOSTest {

	public static void main(String[] args) throws FileNotFoundException, IOException {
	Student s1=new Student(2, "Yash", "shreyash123",20);
	ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("Student.txt"));
	oos.writeObject(s1);
	oos.close();
}
}
