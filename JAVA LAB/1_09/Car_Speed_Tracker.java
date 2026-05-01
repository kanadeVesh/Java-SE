import java.util.Scanner;

class Car_Speed_Tracker{
    static Scanner sc = new Scanner(System.in);
    String carName;
    int incSpeed;
    int decSpeed;
    int currSpeed;
    static int count1,count2;
    int cn1,cn2;
   
    public void accelerate(){
        count1++;
        this.cn1=count1;
         System.out.println("Enter Name for Car "+cn1+":");
         this.carName=sc.next();
         System.out.println("Enter acceleration value for "+this.carName+":");
        this.incSpeed=sc.nextInt();
    }
    public void applyBreaks(){

         System.out.println("Enter break value for "+this.carName+":");
        this.decSpeed=sc.nextInt();
		this.currSpeed=this.incSpeed-this.decSpeed;
    }
    public void showSpeed(){
        System.out.println(this.carName+" accelerated by "+this.incSpeed+"km/h");
        System.out.println(this.carName+" current speed: "+this.incSpeed+"km/h");
        System.out.println(this.carName+" Slowed Down By: "+this.decSpeed+"km/h");
        System.out.println(this.carName+" current speed: "+this.currSpeed+"km/h");
         

    }
	public static void main(String[] args){
		Car_Speed_Tracker cst= new Car_Speed_Tracker();
		Car_Speed_Tracker cst1= new Car_Speed_Tracker();
		Car_Speed_Tracker cst2= new Car_Speed_Tracker();
		
		cst.accelerate();
		cst.applyBreaks();
		cst1.accelerate();
		cst1.applyBreaks();
		cst2.accelerate();
		cst2.applyBreaks();
		cst.showSpeed();
		cst1.showSpeed();
		cst2.showSpeed();
		
	}
}