package Arrays;

public class RideSharingApp {
	public static void findClosestDriver(int etas[]){
        int shortest=etas[0];
        int index=0;
        for(int i=1;i<etas.length;i++){
            if(shortest>etas[i]){
                shortest=etas[i];
                index=i;
            }
        }
        System.out.println(index+" (driver at index "+ index+ "has ETA = "+shortest+" min)");
    }
    public static void main(String[] args){
        int etas[]={7,3,5,2,6};
       findClosestDriver(etas);
    }
}
