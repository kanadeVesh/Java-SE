package com.nit.inputStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileInputStreamTest {

	public static void main(String[] args) {
		
		File file=new File("image.jpg");
		try {
			FileInputStream fis=new FileInputStream(file);
			byte[] image=new byte[256];
		    int data=fis.read(image);
		 
		    FileOutputStream fos=new FileOutputStream("image2.jpg");
		    while(data!=-1) {
		    	fos.write(image, 0, data);
		    	data=fis.read(image);
		    }
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
}
