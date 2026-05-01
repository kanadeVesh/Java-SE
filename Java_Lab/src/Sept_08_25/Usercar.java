package Sept_08_25;

import java.util.Scanner;

public class Usercar {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			Car c1=new Car();
			System.out.println("Enter Fule Cousumed");
			double fuleConsumed=sc.nextDouble();
			System.out.println("Enter Distance Travelled");
			double distanceTravelled=sc.nextDouble();
			
			c1.setFuleConsumed(fuleConsumed);
			c1.setDistanceTravelled(distanceTravelled);
			System.out.println("fule Consumed:"+c1.getFuleConsumed());
			System.out.printf("Distance travelled:%.2f Km/L%n",c1.getDistanceTravelled());
			System.out.println("Mileage:"+c1.calculateMileage());
			System.out.printf("Fule Efficiency:%.2f L/100Km%n",c1.calculateFuleEfficiency());
			sc.close();		
			}
	}

