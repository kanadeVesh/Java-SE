class eligible{
    public static void main(String [] args){
		int age=18;
		String nationality="Indian";
		
		int enteredage=17;
		String enteredN="Indian";
		
		if(enteredage>=age && nationality==enteredN){
			System.out.println("Eligible");
		}else{
			System.out.println("Not eligible");
		}
	}
}