package com.nit.exceptionHandling.lab;

public class OnlineLearningPlatform {
public static void main(String[] args) {
	 Course javaCourse = new ProgrammingCourse("Java Programming"); 
     Course designCourse = new DesignCourse("UI/UX Design");        
     
     
     try {
		javaCourse.enroll(new Student("anuj"));
		javaCourse.enroll(new Student("shreyash"));
		javaCourse.enroll(new Student("anuj"));
	} catch (CourseFullException | AlreadyEnrolledException e) {

		e.printStackTrace();
	}
}
}

interface CourseOperation{
	void enroll(Student s) throws CourseFullException,AlreadyEnrolledException;
	void drop(Student s);
}

abstract class Course implements CourseOperation{
	private String courseName;
	private int maxStudent;
	private Student[] enrolledStudent;
	private int enrolledCount;
	public Course(String courseName, int maxStudent) {
		this.courseName = courseName;
		this.maxStudent = maxStudent;
		this.enrolledStudent= new Student[maxStudent];
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public int getMaxStudent() {
		return maxStudent;
	}
	public int getEnrolledCount() {
		return enrolledCount;
	}
	public void setEnrolledCount(int enrolledCount) {
		this.enrolledCount = enrolledCount;
	}
	public void setMaxStudent(int maxStudent) {
		this.maxStudent = maxStudent;
	}
	//helper method: check if student is already enrolled
	protected boolean isAlreadyEnrolled(Student s) {
        if (s == null || s.getName() == null) return false;
        for (int i = 0; i < enrolledCount; i++) {
            if (s.getName().equals(enrolledStudent[i].getName())) {
                return true;
            }
        }
        return false;
    }
	// helper: add student to array (assumes not full and not already enrolled)
    protected void addStudent(Student s) {
        enrolledStudent[enrolledCount] = s;
        enrolledCount++;
    }
 // helper: remove student by name; shifts array left and decreases count
    protected boolean removeStudent(Student s) {
        if (s == null || s.getName() == null) return false;
        for (int i = 0; i < enrolledCount; i++) {
            if (s.getName().equals(enrolledStudent[i].getName())) {
                // shift left
                for (int j = i; j < enrolledCount - 1; j++) {
                    enrolledStudent[j] = enrolledStudent[j + 1];
                }
                enrolledStudent[enrolledCount - 1] = null;
                enrolledCount--;
                return true;
            }
        }
        return false;
    }
}

class Student{
	private String name;
	Student(String name){
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
class ProgrammingCourse extends Course {
// ProgrammingCourse rule: max 30 students
public ProgrammingCourse(String courseName) {
    super(courseName, 30);
}

@Override
public void enroll(Student s) throws CourseFullException, AlreadyEnrolledException {
    if (isAlreadyEnrolled(s)) {
        throw new AlreadyEnrolledException(s.getName() + " is already enrolled!");
    }
    if (getEnrolledCount() >= getMaxStudent()) {
        throw new CourseFullException("Course full!");
    }
    addStudent(s);
    System.out.println("Enrollment successful for " + s.getName() + " in " + getCourseName());
}
@Override
public void drop(Student s) {
    boolean removed = removeStudent(s);
    if (removed) {
        System.out.println("Drop successful for " + s.getName() + " from " + getCourseName());
    } else {
        System.out.println("Student " + s.getName() + " is not enrolled in " + getCourseName());
    }
}
}

class DesignCourse extends Course {
// DesignCourse rule: max 20 students
public DesignCourse(String courseName) {
    super(courseName, 20);
}

@Override
public void enroll(Student s) throws CourseFullException, AlreadyEnrolledException {
    if (isAlreadyEnrolled(s)) {
        throw new AlreadyEnrolledException(s.getName() + " is already enrolled!");
    }
    if (getEnrolledCount() >= getMaxStudent()) {
        throw new CourseFullException("Course full!");
    }
    addStudent(s);
    System.out.println("Enrollment successful for " + s.getName() + " in " + getCourseName());
}
@Override
public void drop(Student s) {
    boolean removed = removeStudent(s);
    if (removed) {
        System.out.println("Drop successful for " + s.getName() + " from " + getCourseName());
    } else {
        System.out.println("Student " + s.getName() + " is not enrolled in " + getCourseName());
    }
}
}

class CourseFullException extends Exception{
	CourseFullException(String msg){
		super(msg);
	}
}
class AlreadyEnrolledException extends Exception{
	AlreadyEnrolledException(String msg){
		super(msg);
	}
}
