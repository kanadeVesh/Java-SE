package Sept_12_25;

public class Testq1 {
   public static void main(String[] args) {
	
	   MovieTicket m1=new MovieTicket();
	   MovieTicket m2=new MovieTicket();
	   MovieTicket m3=new MovieTicket();
	   
	   m1.setMovieName("Demon Slayers");
	   m1.setTicketPrice(1500);
	   m1.setSeatNumber(4);
	   
	   m2.setMovieName("xyz");
	   m2.setTicketPrice(150);
	   m2.setSeatNumber(4);
	   
	   m3.setMovieName("Demon Slayers Infinity Castle Arc");
	   m3.setTicketPrice(1800);
	   m3.setSeatNumber(4);
	   
	   System.out.println("Movie Name:"+m1.getMovieName()+"\nTicketPrice:"+m1.getTicketPrice()+"\nSeatNumber"+m1.getSeatNumber());
	   System.out.println("Movie Name:"+m2.getMovieName()+"\nTicketPrice:"+m2.getTicketPrice()+"\nSeatNumber"+m2.getSeatNumber());
	   System.out.println("Movie Name:"+m3.getMovieName()+"\nTicketPrice:"+m3.getTicketPrice()+"\nSeatNumber"+m3.getSeatNumber());
	   
	   m1.updateTicketPrice(1234);
	   System.out.println("Updated Ticket Price:"+m1.getTicketPrice());
	   
	   
	   
}
}
