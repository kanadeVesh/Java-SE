package Sept_09_25;

public class MovieTicket {

	private String movieName;
	private int seatNumber;
	private double ticketPrice;
	
	public void setMovieName(String movieName) {
		if(movieName.equals("null") || movieName.equals("")) {
			System.out.println("enter valid input");
			System.exit(0);
		}else {
			this.movieName = movieName;
		}
	}
	public void setSeatNumber(int seatNumber) {
		if(seatNumber>0){
			this.seatNumber = seatNumber;
		}else {
			System.out.println("Enter Valid input");
			System.exit(0);
		}
	}
	public void setTicketPrice(double ticketPrice) {
		if(ticketPrice>0) {
			this.ticketPrice = ticketPrice;
		}else {
			System.out.println("Enter Valid input");
			System.exit(0);
		}
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public String getMovieName() {
		return movieName;
	}
	public int getSeatNumber() {
		return seatNumber;
	}
	
	public String displayDetails() {
		return "MovieName:"+movieName+
				"\nTicketPrice"+ticketPrice+
				"\nSeatNumber:"+seatNumber;
	}
	
	public void updateTicketPrice(double ticketPrice) {
		this.ticketPrice=ticketPrice;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
