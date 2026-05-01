package Sept_12_25;

public class FlightTicket {
  private String passengerName;
  private int flightNo;
  private double ticketPrice;
  
  public void setPassengerName(String passengerName) {
	this.passengerName = passengerName;
}
  public void setFlightNo(int flightNo) {
	this.flightNo = flightNo;
}
  public void setTicketPrice(double ticketPrice) {
	this.ticketPrice = ticketPrice;
}
  public String getPassengerName() {
	return passengerName;
}
  public int getFlightNo() {
	return flightNo;
}
  public double getTicketPrice() {
	return ticketPrice;
}
}
