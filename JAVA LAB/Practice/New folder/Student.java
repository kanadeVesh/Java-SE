import java.util.Scanner;
class Student{
	static Scanner sc=new Scanner(System.in);
    int marks;
    static int count;

    public void marksIp(){
		count++;
		System.out.println("Enter Student"+count+" Marks");
        this.marks=sc.nextInt();
        
    }

    public void isPass(){
        if(this.marks>=40){
            System.out.println("Student "+count+":Pass");
        }else{
            System.out.println("Student "+count+":Fail");
        }
    }
	

    public static void main(String[] args){
        Student s1=new Student();
         Student s2=new Student();
          Student s3=new Student();

          s1.marksIp();
          s1.isPass();
          s2.marksIp();
          s2.isPass();
          s3.marksIp();
          s3.isPass();
          System.out.println("Total Student:"+count);
    }
}
