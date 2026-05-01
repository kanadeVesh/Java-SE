package Sept_12_25;

public class CourseEnrollment {
   private String courseName;
   private String studentname;
   private double fees;
   
   public void setStudentname(String studentname) {
	this.studentname = studentname;
}
   public void setCourseName(String courseName) {
	this.courseName = courseName;
}
   public void setFees(double fees) {
	this.fees = fees;
}
   public String getStudentname() {
	return studentname;
}
   public String getCourseName() {
	return courseName;
}
   public double getFees() {
	return fees;
}
}
