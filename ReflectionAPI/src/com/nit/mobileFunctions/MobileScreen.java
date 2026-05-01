package com.nit.mobileFunctions;

import java.util.Scanner;

public class MobileScreen {
public static void main(String[] args) {
	Mobile iphone=new Mobile();
	
	try(Scanner sc=new Scanner(System.in)){
		
		System.out.println("Insert sim");
		iphone.insertSim(sc.next());
		System.out.println("Sim is successfully activated");
		
		Loop:while(true) {
			System.out.println("Choose one option\n");
			System.out.println("Type 1 to recharge");
			System.out.println("Type 2 for current balance");
			System.out.println("Type 3 to make call");
			System.out.println("Type 4 to send sms");
			System.out.println("Type 5 to exit");
			System.out.println("Enter option:");
			int option=sc.nextInt();sc.nextLine();
			
			switch(option) {
			case 1:
				System.out.println("Enter amount to recharge:");
				iphone.recharge(sc.nextDouble());sc.nextLine();
				break;
			case 2:
			iphone.currentbalance();
			break;
			case 3:
				System.out.println("Enter mobile number: ");
				iphone.call(sc.nextLong());sc.nextLine();
				break;
			case 4:
				System.out.println("Enter mobile number: ");
				long mn=sc.nextLong();sc.nextLine();
				System.out.println("\nType message: ");
				String msg=sc.nextLine();sc.nextLine();
				System.out.println(iphone.sms(mn, msg));
			    break;
			case 5:
				System.out.println("Thanku , tata,bye bye");
				break Loop;
			default:
				System.out.println("Choose valid option");
			}
		}
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
	
	
}
}
