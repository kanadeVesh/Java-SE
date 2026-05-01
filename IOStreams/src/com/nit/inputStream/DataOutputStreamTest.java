package com.nit.inputStream;

import java.io.DataInputStream;
import java.io.FileInputStream;

public class DataOutputStreamTest {

	public static void main(String[] args) {
		
		try {
			DataInputStream dis=new DataInputStream(new FileInputStream("primitives.txt"));
			System.out.println(dis.readInt());
			System.out.println(dis.readFloat());
			System.out.println(dis.readUTF());
			dis.close();
		} catch (Exception e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
