package com.nit.lab;
import java.util.function.Consumer;
public class AtmPinValidator {

	public static void validatePin(int pin) {
		if(pin>0) {
			System.out.println("Valid Pin");
		}else {
			System.out.println("Invalid pin");
		}
	}
	
	public static void main(String[] args) {
		int pin=1234;
		
		Consumer<Integer> c=AtmPinValidator::validatePin;
		c.accept(pin);
	}
}
