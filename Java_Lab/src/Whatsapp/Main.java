package Whatsapp;

public class Main {
    public static void main(String[] args) {
		Profile p=new Profile();
		Profile p1=new Profile("Shreyash");
		Profile p2=new Profile("Yash",123453211);
		
		System.out.println(p.displayProfile()+" \n"+p1.displayProfile()+" \n"+p2.displayProfile());
		  
	}
}
