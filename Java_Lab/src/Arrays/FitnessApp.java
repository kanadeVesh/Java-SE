package Arrays;

public class FitnessApp {
	 public static void analyzeStepData(int[] weeklySteps){
	        int count=0;
	        for(int i=0;i<weeklySteps.length;i++){
	            if(weeklySteps[i]>=10000){
	                count++;
	            }
	        }
	        System.out.print("Goal Days: "+count);
	    }
	    public static void main(String[] args){
	        int arr[]={12000, 8000, 15000, 10000, 7000, 11000, 9000};
	        analyzeStepData(arr);
	    }
}
