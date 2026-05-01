package Sept_09_25;

public class FitnessTracker {
     private int steps;
     private double caloriesBurned;
     private int activeMinutes;
     
     public void setSteps(int steps) {
    	 if(steps>0) {
    		 this.steps = steps;
    	 }else {
    		 System.out.println("please enter valid data");
    		 System.exit(0);
    	 }
	}
     
     public void setCaloriesBurned(double caloriesBurned) {
		if(caloriesBurned>0) {
			this.caloriesBurned = caloriesBurned;
		}else {
			System.out.println("please enter valid data");
   		 System.exit(0);
		}
	}
     
     public void setActiveMinutes(int activeMinutes) {
		if(activeMinutes>0) {
			this.activeMinutes = activeMinutes;
		}else {
			System.out.println("please enter valid data");
   		 System.exit(0);
		}
	}
     public int getSteps() {
		return steps;
	}
     public double getCaloriesBurned() {
		return caloriesBurned;
	}
     public int getActiveMinutes() {
		return activeMinutes;
	}
     
     public String displayDetails() {
    	  
    	 return "TotalSteps:"+steps+
    			 "\nCalories burn:"+caloriesBurned+
    			 "\nActiveMinutes:"+activeMinutes;
     }
     
     public void updateData(int steps,double caloriesBurn) {
    	 this.steps=steps;
    	 this.caloriesBurned=caloriesBurn;
     }
     
 
}
