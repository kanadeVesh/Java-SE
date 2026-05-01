package LinkdnModule;

public class User {
	public static void main(String []args){
	    Profile profile1 = new Profile();//ref 1010
	    Address address1 = new Address();

	    Profile profile2 = new Profile();//ref 2020
	    Address address2 = new Address();

	    LinkedIn.createProfile(profile1,address1);//ref 1010 passed
	    LinkedIn.createProfile(profile2,address2);
	    System.out.println(LinkedIn.viewProfile(profile1));
	    }
}
