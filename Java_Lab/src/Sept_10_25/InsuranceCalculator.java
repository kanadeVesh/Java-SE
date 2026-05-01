package Sept_10_25;
import java.util.Scanner;
public class InsuranceCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Vehicle v=new Vehicle();
		InsurancePremium p=new InsurancePremium();
		
		System.out.println("Enter Vehicle Type=car/bike/truck:");
		v.setVehicleType(sc.next());
		System.out.println("Enter Vehicle Age:");
		v.setVehicleAge(sc.nextInt());
		System.out.println("Enter Vehicle value:");
		double vehicleValue=sc.nextDouble();
		
		System.out.printf("Insurance Premium: %.1f",InsurancePremium.calculatePremium(v, p, vehicleValue));
		sc.close();
	}

}
