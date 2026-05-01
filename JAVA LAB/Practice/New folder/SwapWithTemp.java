/*Q3. Swap two numbers using third variable.

Class Name: SwapWithTemp
Attributes:
private int num1;
private int num2;
private int temp;
*/
import java.util.Scanner;
class SwapWithTemp{
  public static void main(String[] args){
	  Scanner sc=new Scanner(System.in);
	  
	  int a=sc.nextInt();
	  int b=sc.nextInt();
	  
	  int temp=a;
	  a=b;
	  b=temp;
	  
	  System.out.println("values after swap is"+a+"and"+b);
  }
}