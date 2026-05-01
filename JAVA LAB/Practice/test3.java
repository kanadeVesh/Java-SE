import java.util.Scanner;
class test3{
 
 public static String compare(int a,int b){
        if(a>b){
		  return a+" is greater";
		}else if(b>a){
		  return b+" is greater";

		}else{
			return "Equal Numbers";
		}
 }
 public static void main(String []args){
	 Scanner sc=new Scanner(System.in);
	 int a=sc.nextInt();
	 int b=sc.nextInt();
	 System.out.println(compare(a,b));
 }
}