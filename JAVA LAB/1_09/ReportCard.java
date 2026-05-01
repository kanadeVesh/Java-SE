import java.util.Scanner;
class ReportCard{
    static Scanner sc=new Scanner(System.in);
    String studentname;
    int marks;
    static int count;
    int stuId;

    public void getDetails(){
        this.count++;
        this.stuId=this.count;
        System.out.println("Enter name of Student "+stuId+":");
        this.studentname=sc.nextLine();
        System.out.println("Enter Marks of Student "+stuId+":");
        this.marks=sc.nextInt();

        
    }
	public void displayDetails(){
		
        System.out.println("Name:"+this.studentname+" | "+"Marks:"+this.marks); 
	}

    public static void main(String[] args){
        ReportCard c1= new ReportCard();
        ReportCard c2= new ReportCard();
        ReportCard c3= new ReportCard();

        c1.getDetails();
		sc.nextLine();
        c2.getDetails();
		sc.nextLine();
        c3.getDetails();
		System.out.println("--- Report Cards ---");
		c1.displayDetails();
		c2.displayDetails();
		c3.displayDetails();
    }
}