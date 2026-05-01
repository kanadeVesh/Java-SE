package Sept_18_25;

public class Student {
    private String name;
    private int rollNo;
    private String course;
    
    public Student(String name,int rollNo,String course) {
		if(name.equals(" ") || name.equals(null)) {
			System.out.println("Error indicating invalid name.");
			System.exit(0);
		}else {
			this.name=name;
			
		}
		if(rollNo>0) {
			this.rollNo=rollNo;
		}else {
			System.out.println("Invalid input");
		}
    	if(course.isEmpty()) {
    		System.out.println("Error indicating invalid course.");
    	}
    	else {
    		this.course=course;
    	}
		
	}
    
    public String displayDetails() {
    	return "Sname"+name+
    			"\nRoll No"+rollNo+
    			"\nCourse name"+course;
    }
    
    
}
