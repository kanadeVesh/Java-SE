package Sept_19_25;

public class StudentMain {
   public static void main(String []args) {
	   Student s=new Student("Shreyash",22,10,"NIT");
	   System.out.println(s.display());
	   Student s1=new Student(s);
	   System.out.println(s1.display());
   }
}
