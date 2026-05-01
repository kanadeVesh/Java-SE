package Arrays;

import java.util.Scanner;

public class Array_Element_Index_Search {
	public static void main(String[] args){
	     Scanner sc=new Scanner(System.in);
	     int size=sc.nextInt();
	     int arr[]=new int[size];
	     for(int i=0;i<arr.length;i++){
	        arr[i]=sc.nextInt();
	     }
	     int element=sc.nextInt();
	     boolean isfound=false;
	     for(int i=0;i<arr.length;i++){
	        if(element==arr[i]){
	            System.out.println("Number found at index "+i+".");
	            isfound=true;
	            break;
	        }
	       
	     }
	      if(isfound!=true){
	            System.out.println("Number not found in array.");
	        }
	     
	    }
}
