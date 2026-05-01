package Sept_09_25;
import java.util.Scanner;
public class UserBookMyShow {
	public static void main(String[] args) {
		MovieTicket m1=new MovieTicket();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Movie name:");
		m1.setMovieName(sc.nextLine());
		System.out.println("Enter Ticket Price:");
		m1.setTicketPrice(sc.nextInt());
		System.out.println("Enter Seat number");
		m1.setSeatNumber(sc.nextInt());
		System.out.println(m1.displayDetails());
		
		System.out.println("Enter updated Ticket price for movie:"+m1.getMovieName());
		m1.updateTicketPrice(sc.nextDouble());
		System.out.println("Updated Ticket Price for movie: "+m1.getMovieName()+" is:"+m1.getTicketPrice());
		sc.close();
	}
	
	

}
