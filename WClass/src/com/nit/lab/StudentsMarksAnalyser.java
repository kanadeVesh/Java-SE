package com.nit.lab;

public class StudentsMarksAnalyser {
public static void main(String[] args) {
	int m1=10;
	int m2=30;
	int m3=40;
	
	MarksAnalyzer m=new MarksAnalyzer(m1,m2,m3);
	System.out.println(m.avgrage());
	
}
}

class MarksAnalyzer{
	private Integer m1,m2,m3;
	MarksAnalyzer(int m1,int m2,int m3){
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
	}
	
	public double avgrage() {
		double avrg=(m1+m2+m3)/3;
		return avrg;
	}
	
}