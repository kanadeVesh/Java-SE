package com.nit.inputStream;

import java.io.Serializable;

public class Student implements Serializable {

	private static final long serialVersionUID = 1L;
	private int rollNo;
	private String name;
	private transient String password;
	private double marks;
	
	

	public Student(int rollNo, String name, String password, double marks) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.password = password;
		this.marks = marks;
	}



	

}
