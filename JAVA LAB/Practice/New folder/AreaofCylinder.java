/*
Q1. Surface Area of a Cylinder
Write a Java program to calculate the total surface area of a cylinder.
Formula: Area = A = 2πrh + 2πr^2 (take π = 3.14 or Math.PI)
r = Radius
h = Height

Class Name: CylinderSurfaceArea
Attributes (Variables):
private double radius;
private double height;
private double area;

*/
import java.util.Scanner;
class AreaofCylinder{
	private static double radius;
		 private static double height;
		 private static double area;
     public static void main(String [] args){
		 Scanner sc=new Scanner(System.in);
		 
		 radius =sc.nextDouble();
		 height=sc.nextDouble();
		 
		 area=(2*3.14*radius*height)+(2*3.14*radius*radius);
		 System.out.println("Area is "+ area);
		 
		 
		 
	 }
}