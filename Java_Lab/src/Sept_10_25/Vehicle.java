package Sept_10_25;

public class Vehicle {

	private String vehicleType;
    private int vehicleAge;

    public void setVehicleType(String vehicleType){
        this.vehicleType=vehicleType;
    }
    public void setVehicleAge(int vehicleAge){
        this.vehicleAge=vehicleAge;
    }

    public String getVehicleType(){
        return vehicleType;
    }
    public int getVehicleAge(){
        return vehicleAge;
    }

    public String displayDetails(){
        return "Vehicle Type:"+vehicleType+
               "\nVehicle Age:"+vehicleAge;
    }
}

