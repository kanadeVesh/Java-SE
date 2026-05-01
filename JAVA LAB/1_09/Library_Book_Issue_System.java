import java.util.Scanner;
class Library_Book_Issue_System{
    String title;
    String author;
    boolean isIssued;

    public void setBooksDetails(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Title of book");
        this.title=sc.next();
        System.out.println("Enter author of book");
        this.author=sc.next();
    }

    public void issueBook(){
       this.isIssued = true; 
    }
    void returnBook(){
        this.isIssued = false;
    }
    public void displayBook(){
     System.out.println("Book Details:");
     System.out.println("Title"+this.t);
     System.out.println("");
     System.out.println("");
     if(this.isIssued){
        System.out.println("issued");
     }else{
        System.out.println("available");
     }
    }
    public static void main(String[]args){

      Library_Book_Issue_System x = new Library_Book_Issue_System();
      x.setBooksDetails();
      x.issueBook();
      x.returnBook();
      x.displayBook();

    }
}
