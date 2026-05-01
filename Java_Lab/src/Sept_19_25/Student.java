package Sept_19_25;

public class Student {
	String name;
	int age;
	static int gradeLevel;
	String schoolName;
	
	Student(String name,int age,int gradeLevel,String schoolName){
		this.name=name;
		this.age=age;
		Student.gradeLevel=gradeLevel;
		this.schoolName=schoolName;
	}
	Student(Student s){
		this.name=s.name;
		this.age=s.age;
		Student.gradeLevel++;
		this.schoolName=s.schoolName;
	}
	public String display() {
		return "Name:"+name+
				"\nage:"+age+
				"\nGradeLevel:"+gradeLevel+
				"\nSchoolName:"+schoolName+
				"\n\n";
	}
}
