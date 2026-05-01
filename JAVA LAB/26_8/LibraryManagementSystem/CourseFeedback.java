/*
Q3. Online Course Feedback
Scenario:
After completing an online course, the platform collects feedback from users.
Requirements:
Variables:
name (String) -> student’s name.
courseName (String) -> course title.
rating (float) -> rating out of 5.
feedback (String) -> written feedback.

Methods:
collectFeedback() -> takes input using Scanner (handle nextLine() properly after next()
                                                to avoid newline issues).
displayFeedback() -> prints a thank-you message and feedback summary.

Expected Output Example:

Thank you, Meera!
Course: Java Programming
Rating: 4.5 / 5
Feedback: Very informative and well structured
*/

class CourseFeedback{
   String studentName;
   String courseName;
   float rating;
   String feedback;
   public void collectFeedback(String studentName,String courseName,float rating,String feedback){
      this.studentName=studentName;
	  this.courseName=courseName;
	  this.rating=rating;
	  this.feedback=feedback;
   }
}