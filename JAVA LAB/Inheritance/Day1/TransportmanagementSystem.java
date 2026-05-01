class  Vehicle
{
	String brandName;
	double speed;
	
	Vehicle(String brandName,double speed){
		this.brandName=brandName;
		this.speed=speed;
	}
	
	public void displayDetails(){
		System.out.println("BrandName:"+brandName);
		System.out.println("Speed:"+speed);
	}
	
}

class Car extends Vehicle
{
	String carModel;
	String fuleType;
	
	Car(String brandName,double speed,String carModel,String fuleType){
    super(brandName,speed);
	this.carModel=carModel;
	this.fuleType=fuleType;
}
   public void displayCarDetails(){
     displayDetails();
	 System.out.println("CarModel:"+carModel);
	 System.out.println("fuleType:"+fuleType);
   }
}

class TransportManagementSystem
{
	public static void main(String[] args){
		Car car=new Car("Tata",200,"nano","Water");
		car.displayCarDetails();
	}
}