class SocialMediaApplication 
{
	public static void main(String[] args) 
	{
		Influencer influencer=new Influencer("Bhuvan Bam","BB@gmail.com",10000,"Active");
		RegularUser regularUser=new RegularUser("Shreyash","Shreyash@gmail.com",23,259);
		influencer.displayInfluncerDetails();
		regularUser.displayRegularUser();
	}
}
class User
{
	String uName;
	String email;
	
	User(String uName,String email){
		this.uName=uName;
		this.email=email;
	}
	
	public void displayDetails(){
		System.out.println("User Name:"+uName);
		System.out.println("Email:"+email);
	}
}

class Influencer extends User
{
	int followerCount;
	String sponsorShipStatus;
	
	Influencer(String uName,String email,int followerCount,String sponsorShipStatus){
		super(uName,email);
		this.followerCount=followerCount;
		this.sponsorShipStatus=sponsorShipStatus;
	}
	
	public void displayInfluncerDetails(){
		displayDetails();
		System.out.println("Followers:"+followerCount+"\nSponsorShipStatus:"+sponsorShipStatus);
	}
}

class RegularUser extends User
{
	int postCount;
	int friendsCount;
	
	RegularUser(String uName,String email,int postCount,int friendsCount){
		super(uName,email);
		this.postCount=postCount;
		this.friendsCount=friendsCount;
	}
	
	public void displayRegularUser(){
		displayDetails();
		System.out.println("PostCount:"+postCount+"\nFriendsCount:"+friendsCount);
	}
}
