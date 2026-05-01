package com.nit.lab;

public class NetSalaryCalculator {
public static void main(String[] args) {
	SalaryCalculator s=new SalaryCalculator(10000,5000.0);
	System.out.println(s.getNetSal());
}
}

class SalaryCalculator{
	private double baseSal;
	private Double bonus;
	
	public SalaryCalculator(double baseSal,Double bonus) {
		this.baseSal=baseSal;
		this.bonus=bonus;
	}
	
	public double getNetSal() {
		if(bonus==null) {
			bonus=0.0;
		}
		return baseSal+bonus;
	}
}