package Sept_19_25;

public class MainHospital {
  public static void main(String[] args) {
	  Hospital h=new Hospital("Shreyash","serious","22/2/2025","Marne wala hai");
	  Hospital h1=new Hospital(h,"25/3/2025","Bach gaya");
	  System.out.println(h.display()+" "+h1.display());
}
  
}
