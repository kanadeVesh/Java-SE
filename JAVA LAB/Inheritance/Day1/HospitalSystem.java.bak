class HospitalSystem 
{
	public static void main(String[] args) 
	{
		Doctor doctor=new Doctor("Nit123","Shreyash","MBBS");
		Nurse nurse=new Nurse("Sw123","Swati","Farmacy");
		doctor.displayDoctorsDetail();
		nurse.displayNurseDetail();
	}
}

class Staff
{
	String staffId;
	String name;
	
	Staff(String staffId,String name){
		this.staffId=staffId;
		this.name=name;
	}
	
	public void displayDetails(){
		System.out.println("Staff Id:"+staffId);
		System.out.println("Name:"+name);
	}
}

class Doctor extends Staff
{
	String specialization;
	
	Doctor(String staffId,String name,String specialization){
		super(staffId,name);
		this.specialization=specialization;
	}
	public void displayDoctorsDetail(){
		displayDetails();
		System.out.println("specialization:"+specialization);
	}
}

class Nurse extends Staff
{
	String department;
	Nurse(String staffId,String name,String department){
		super(staffId,name);
		this.department=department;
	}
	public void displayNurseDetail(){
		displayDetails();
		System.out.println("Deparment:"+department);
	}
}
