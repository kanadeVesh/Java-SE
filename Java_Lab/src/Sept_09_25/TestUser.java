package Sept_09_25;
import java.util.Scanner;
public class TestUser {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   FitnessTracker f=new FitnessTracker();
	   
	   System.out.println("Enter total steps:");
	   f.setSteps(sc.nextInt());
	   System.out.println("Enter calories Burn:");
	   f.setCaloriesBurned(sc.nextDouble());
	   System.out.println("Enter Active Minutes:");
	   f.setActiveMinutes(sc.nextInt());
	   
	   System.out.println(f.displayDetails());
	   
	   f.updateData(1500, 500.10);
	   System.out.println("Updated Steps"+f.getSteps()+"\nUpdated Calories"+f.getCaloriesBurned());
	   sc.close();
}
   
   
}
