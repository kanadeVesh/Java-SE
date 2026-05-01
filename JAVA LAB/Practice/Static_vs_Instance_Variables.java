import java.util.Scanner;
class Static_vs_Instance_Variables{
    int count;
    static int totalCount;
    public void counter(){
        this.count++;
		totalCount++;
		
    }
    public void showCount(){
        System.out.print("count= "+this.count+", ");
        System.out.println("count= "+totalCount);
    }

    public static void main(String[] args){
       Static_vs_Instance_Variables s1= new Static_vs_Instance_Variables();
	   Static_vs_Instance_Variables s2= new Static_vs_Instance_Variables();
	   Static_vs_Instance_Variables s3= new Static_vs_Instance_Variables();
	   System.out.println("obj 1");
	   s1.counter();
	   s1.showCount();
	   System.out.println("obj 2");
	    s2.counter();
	   s2.showCount();
	   System.out.println("obj 3");
	   s3.counter();
	   s3.showCount();
        
       
    }
}