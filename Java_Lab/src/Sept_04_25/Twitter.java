package Sept_04_25;
//1. Twitter – User & Tweet System
//
//Instance variables: userId, username, followersCount
//Static variable: platformName = "Twitter"
//Methods (all void):
//postTweet(String content) -> prints tweet with username
//followUser(String anotherUser) -> prints follow action & increases followersCount
//displayUserInfo() -> prints user details
//
//Task: Create 2 users, make them follow each other, post tweets, and display their info.


import java.util.Scanner;
public class Twitter {
	static String plateformName="Twitter";
    String userName;
    int userId;
    int followersCount;
	static Scanner sc=new Scanner(System.in);
    public void signUp() {
    	System.out.println("Enter Username");
    	this.userName=sc.nextLine();
    	System.out.println("Enter User Id");
    	userId=sc.nextInt();
    
    }
    
    public void postTweet() {
    	   String tweet="This is my First Tweet";
    	   System.out.println("UserName:"+this.userName);
    	   System.out.println("-------------------------");
    	   System.out.println("Tweet:");
    	   System.out.println(tweet);
    }
    
    public void followUser(Twitter anotherUser) {
    	  anotherUser.followersCount++;
    }
    
    public void displayUserInfo(){
    	  System.out.println("Username:"+this.userName);
    	  System.out.println("UserId:"+this.userId);
    	  System.out.println("Followers:"+this.followersCount);
    	  System.out.println();
    }
    
    public static void main(String[] args) {
    	Twitter u1=new Twitter();
    	Twitter u2=new Twitter();
    	
    	u1.signUp();
    sc.nextLine();
    u2.signUp();
    	u1.postTweet();
    	u2.postTweet();
    	u1.followUser(u2);
    u2.followUser(u1);
    	u1.displayUserInfo();
    	u2.displayUserInfo();
	}
    
}
