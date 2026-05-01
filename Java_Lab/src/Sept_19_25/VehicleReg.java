package Sept_19_25;

public class VehicleReg {
	String ownerName;
	String model;
	String color;
	String registrationNumber;
	
	VehicleReg(String ownerName,String model,String color,String registrationNumber){
		this.ownerName=ownerName;
		this.model=model;
		this.color=color;
		this.registrationNumber=registrationNumber;
	}
	VehicleReg(VehicleReg v,String ownerName){
		this.ownerName=ownerName;
		this.model=v.model;
		this.color=v.color;
		this.registrationNumber=v.registrationNumber;
	}
	
	public String display() {
		return "Owner Name"+ownerName+
				"\nModel:"+model+
				"\ncolor:"+color+
				"\nregistration Number:"+registrationNumber+
				"\n\n";
	}
}
