package com.nit.functionalInterface.lab;

public class CalculateSqOfNum {
public static void main(String[] args) {
	Square s=(num)-> num*num;
	System.out.println(s.calculate(2));
}

}

interface Square{
	int calculate(int num);
}
