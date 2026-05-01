package com.nit.lab;

public class TemperatureSensorReading {
public static void main(String[] args) {
	TemperatureReader t=new TemperatureReader("40");
	t.convertToDouble();
	t.showStatus();
}
}

class TemperatureReader{
	String temperature;
	
	public TemperatureReader(String temperature) {
		this.temperature=temperature;
	}
	
	public double convertToDouble() {
		double temp=0;
		if(temperature.isEmpty()) {
			System.out.println("Invalid input");
			System.exit(0);
		}else {
			temp=Double.parseDouble(temperature);
		}
		return temp;
	}
	public void showStatus() {
		if(convertToDouble()<=40) {
			System.out.println("Normal temperature");
		}
		else {
			System.out.println("High Temperature Alert");
		}
	}
}