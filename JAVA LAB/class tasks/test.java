class test{
  static int ticketPrice;
  static String companyName;
  static int wheels;
  
  public static void setvalues(){
      ticketPrice=100;
	  wheels=4;
	  System.out.println(ticketPrice);
	  System.out.println(wheels);
  }
  public static void setname(){
     companyName="Google";
	 System.out.println(companyName);
  }
  
  public static void main(String[] args){
     setvalues();
	 setname();
	 
  }
}