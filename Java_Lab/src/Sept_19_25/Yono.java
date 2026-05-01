package Sept_19_25;

public class Yono {
    public static void main(String[] args) {
    	BankUser b=new BankUser("Shreyash","1234546","ABC12XYZ",1000000);
    	BankUser b1=new BankUser(b,"223344","ZXE1234");
    	System.out.println(b.displayDetails()+" "+b1.displayDetails());
    	
    }
}
