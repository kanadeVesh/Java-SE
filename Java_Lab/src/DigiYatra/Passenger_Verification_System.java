package DigiYatra;

public class Passenger_Verification_System {
	private String fullName;
    private String passengerId;
    private String passportNumber;
    private String flightNumber;

    Passenger_Verification_System(String fullName,String passengerId,String passportNumber,String flightNumber){
        this.fullName=fullName;
        this.passengerId=passengerId;
        this.passportNumber=passportNumber;
        this.flightNumber=flightNumber;

    }

    public void verifyIdentity(){
        if(fullName.isEmpty()|| passengerId.isEmpty() || passportNumber.isEmpty() || flightNumber.isEmpty()){
            System.out.println("Verification Status: Failed, Empty field Detected");
            System.exit(0);
        }else{
            System.out.println("Verification Status: Success");
        }
    }

    public void verifyIdentity(String passportNumber){
        if(passportNumber.matches("[A-Z0-9]{8}")){
            System.out.println("Passport Verification: Valid");
        }else{
            System.out.println("Passport Verification: Invalid Formate");
            System.exit(0);
        }
    }


}
