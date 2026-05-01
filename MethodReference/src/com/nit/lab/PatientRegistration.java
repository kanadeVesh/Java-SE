package com.nit.lab;
import java.util.function.Function;
public class PatientRegistration {
	public static void main(String[] args) {
		
		Function<String,Patient> s=Patient::new;
		System.out.println(s.apply("Vedant").toString());
	}
}

class Patient{
	String name;
	Patient(String name){
		this.name=name;
	}
	@Override
	public String toString() {
		return "Patient [name=" + name + "]";
	}
}
