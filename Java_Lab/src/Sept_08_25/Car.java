package Sept_08_25;

public class Car {
    private double fuleConsumed;
    private double distanceTravelled;
    
    public void setFuleConsumed(double fuleConsumed) {
    	this.fuleConsumed=fuleConsumed;
    }
  
    public void setDistanceTravelled(double distanceTravelled) {
    	this.distanceTravelled=distanceTravelled;
    	
    }
    
    public double calculateMileage() {
    	double mileage=0;
    	mileage=(this.distanceTravelled/this.fuleConsumed);
    	return mileage;
    }
    public double calculateFuleEfficiency() {
    	double fuleEfficiency=0;
    	fuleEfficiency=(fuleConsumed/distanceTravelled)*100;
    	return fuleEfficiency;
    }
    public double getFuleConsumed() {
    	return this.fuleConsumed;
    }
    public double getDistanceTravelled() {
    	return this.distanceTravelled;
    }
    
    
}


