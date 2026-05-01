class Person
{
	String name;
	int age;
	
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	public void displayDetails(){
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
}

class Student extends Person
{
	String studentId;
	String course;
	
	Student(String name,int age,String studentId,String course){
		super(name,age);
		this.studentId=studentId;
		this.course=course;
	}
	public void displayStudentDetails(){
		displayDetails();
		System.out.println("Student Id:"+studentId);
		System.out.println("Course Name:"+course);
	}
}
class GraduateStudent extends Student
{
	String degreeType;
	int yearOfPassing;
	
	GraduateStudent(String name,int age,String studentId,String course,String degreeType,int yearOfPassing){
		super(name,age,studentId,course);
		this.degreeType=degreeType;
		this.yearOfPassing=yearOfPassing;
	}
	
	public void displayGraduateStudentDetails(){
		displayStudentDetails();
		System.out.println("Degree Type:"+degreeType);
		System.out.println("Year Of Passing:"+yearOfPassing);
	}
}

class UniversityManagementSystem
{
	public static void main(String[] args){
		GraduateStudent graduateStudent=new GraduateStudent("Shreyash",21,"NIT18","IT","B.E in IT",2025);
		graduateStudent.displayGraduateStudentDetails();
	}
}
