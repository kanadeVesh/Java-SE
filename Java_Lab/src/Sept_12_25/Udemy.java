package Sept_12_25;

public class Udemy {
   public static void main(String[] args) {
	   CourseEnrollment c=new CourseEnrollment();
	   c.setCourseName("Full stack Java Dev");
	   c.setStudentname("Shreyash");
	   c.setFees(30000);
	   
	   System.out.println("Course name:"+c.getCourseName());
	   System.out.println("student Name:"+c.getStudentname());
	   System.out.println("Fees:"+c.getFees());
}
}
