package Whatsapp;

public class Profile {
   String name;
   long mobileNumber;
   String quote;
   String dp;
   
   Profile(){
	name="anonymous";
	quote=" ";
	dp="?";
	mobileNumber=0;
   }
   Profile(String name){
	   this.name=name;
	    quote=" ";
	    dp="?";
	   mobileNumber=0;
   }
   Profile(String name,long mobileNumber){
	   this.name=name;
	    quote=" ";
	    dp="?";
	   this.mobileNumber=mobileNumber;
   }
   public String displayProfile() {
	     return "Name:"+name+
	    		    "\nquote"+quote+
	    		    "\nMobile Number"+mobileNumber+
	    		    "\ndp"+dp;
   }
}
