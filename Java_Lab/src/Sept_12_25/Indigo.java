package Sept_12_25;

public class Indigo {
   public static void main(String[] args) {
	FlightTicket t=new FlightTicket();
	t.setPassengerName("abc");
	t.setFlightNo(12);
	t.setTicketPrice(444);
	
	System.out.println(t.getPassengerName()+" "+t.getFlightNo()+" "+t.getTicketPrice());
}
}
