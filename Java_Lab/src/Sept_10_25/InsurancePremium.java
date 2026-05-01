package Sept_10_25;

public class InsurancePremium {
	private double premiumAmount;
    public double getPremiumAmount(){
        return premiumAmount;
    }
    public static double calculatePremium(Vehicle v,InsurancePremium p,double vehicleValue){
        if(v.getVehicleType().equals("car")) {
        	if(v.getVehicleAge()<5){
                p.premiumAmount=0.05*vehicleValue;
               
            }else if(v.getVehicleAge()>5 && v.getVehicleAge()<10){
               p.premiumAmount=0.07*vehicleValue;
            }else {
                p.premiumAmount=0.10*vehicleValue;
            }
        }else if(v.getVehicleType().equals("motorcycle")) {
        	  if(v.getVehicleAge()<3) {
        		  p.premiumAmount=0.03*vehicleValue;
        	  }else if(v.getVehicleAge()>3 && v.getVehicleAge()<8) {
        		  p.premiumAmount=0.05*vehicleValue;
        	  }else {
        		  p.premiumAmount=0.08*vehicleValue;
        	  }
        }else if(v.getVehicleType().equals("truck")) {
        	 if(v.getVehicleAge()<5) {
            p.	premiumAmount=0.06*vehicleValue;
            }else if(v.getVehicleAge()>5 && v.getVehicleAge()<8) {
            	p.premiumAmount=0.08*vehicleValue;
            }else {
            p.premiumAmount=0.12*vehicleValue;
            }
        	 
        }
        return p.premiumAmount;
    }
}
