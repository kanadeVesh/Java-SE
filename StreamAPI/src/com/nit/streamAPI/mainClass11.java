package com.nit.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


/*
 WAP to create a list of students with their names,rollno,section 
 Sort and display t heir details in ascending order of their rollno
 */
public class mainClass11 {
	public static void main(String[] args) {
		List<Students> students=Arrays.asList(
				new Students("Yash",101,"A"),
				new Students("Vedant",105,"B"),
				new Students("Vesh",104,"C"),
				new Students("Shreyash",102,"A"),
				new Students("Vinay",103,"A")
				);
		System.out.println("Students in class are");
		students.forEach(System.out::println);
		System.out.println();
		System.out.println("students after sorted based on rollNo");
		students.stream().sorted(Comparator.comparing(s->s.rollNo)).forEach(System.out::println);
		
		/*
		 sorted(): it is use to sort the elements of a stream in nso if they 
		 are string.
		 
		 We can use comparator to sort the integer based on our requirement.(CSO)
		 */
	}
}
class Students{
	String name;
	int rollNo;
	String sec;
	public Students(String name, int rollNo, String sec) {
		this.name = name;
		this.rollNo = rollNo;
		this.sec = sec;
	}
	@Override
	public String toString() {
		return "[name=" + name + ", rollNo=" + rollNo + ", sec=" + sec + "]";
	}
	
	
	
}