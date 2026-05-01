/*
Q5. College Result Generation
Scenario:
A result generator calculates a student’s total marks, average, and result status.
Requirements:
Variables:
subject1 (int) -> marks of subject 1.
subject2 (int) -> marks of subject 2.
subject3 (int) -> marks of subject 3.
total (int) -> total of all subjects.
average (float) -> average marks.
resultStatus (boolean/String) -> "Pass" if average ≥ 35, else "Fail".

Methods:
calculateResult() -> computes total and average.
displayResult() -> prints marks, total, average, and result.

Expected Output Example:
Subject 1: 40
Subject 2: 55
Subject 3: 60
Total: 155
Average: 51.6
Result: Pass
*/

class ResultGenerator{
   String studentname;
   int physics;
   int chemistry;
   int maths;
   float total;
   float average;
   String result;
   
   public void calculateResult(String sName,int p,int c,int m){
	   this.studentname=sName;
	   this.physics=p;
	   this.chemistry=c;
	   this.maths=m;
	   this.total=p+c+m;
	   this.average=total/3;

	   if(average>=35){
		   this.result="Pass";
	   }else{
		   this.result="Fail";
	   }
   }
   
   public void displayResult(){
	   System.out.println("Student Name:"+this.studentname);
	   System.out.println("marks in Physics: "+this.physics);
	   System.out.println("marks in Chemistry: "+this.chemistry);
	   System.out.println("marks in maths: "+this.maths);
	   System.out.println("Total marks: "+this.total);
	   System.out.println("Average: "+this.average);
	   System.out.println("Result Status: "+this.result);
   }
}