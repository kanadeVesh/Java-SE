package com.nit.inputStream;

import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class DataInputStreamTest {
public static void main(String[] args) {
	
	try {
		DataOutputStream dis=new DataOutputStream(new FileOutputStream("primitives.txt"));
		dis.writeInt(07);
		dis.writeFloat(0.007f);
		dis.writeUTF("Shreyash Bhau");
		dis.close();
		
	} catch (FileNotFoundException e) {
		
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
