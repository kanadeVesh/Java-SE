package Sept_19_25;

public class VehicleMain {
   public static void main(String[] args) {
	   VehicleReg v=new VehicleReg("Shreyash","Alto","blue","00000123");
	   VehicleReg v1=new VehicleReg(v,"Swati");
	   System.out.println(v.display()+" "+v1.display());
   }
}
